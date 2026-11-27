import 'package:dio/dio.dart';
import '../models/fact_model.dart';

class FactsService {
  final Dio _dio;
  FactsService(this._dio);

  Future<List<FactModel>> fetchFacts(String category) async {
    try {
      final response = await _dio.get(
        'facts',
        queryParameters: {'category': category},
      );

      final List<dynamic> data = response.data as List<dynamic>;
      return data.map((json) => FactModel.fromJson(json)).toList();
    } on DioException catch (e) {
      if (e.response?.statusCode == 401 || e.response?.statusCode == 403) {
        throw Exception('Ошибка авторизации. Проверьте API-ключ.');
      } else if (e.response?.statusCode == 402) {
        throw Exception('Эта категория доступна только в Premium-тарифе.');
      } else if (e.type == DioExceptionType.connectionTimeout ||
          e.type == DioExceptionType.receiveTimeout) {
        throw Exception('Превышено время ожидания. Проверьте интернет.');
      } else if (e.type == DioExceptionType.connectionError) {
        throw Exception('Нет подключения к интернету.');
      }
      throw Exception('Ошибка сети: ${e.message}');
    }
  }
}