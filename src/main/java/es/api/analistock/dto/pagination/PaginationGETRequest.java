package es.api.analistock.dto.pagination;

import java.util.List;

public record PaginationGETRequest(
		
		int pageSize,
		int pageNum,
		long totalElements,
		List<?> content
		) {

}
