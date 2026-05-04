package es.api.analistock.dto.pagination;

import java.util.List;

import io.swagger.v3.oas.annotations.media.Schema;

public record PaginationGETResponse(
		
		int pageSize,
		int pageNum,
		long totalElements,
		List<?> content
		) {

}
