package com.local;

import org.elasticsearch.action.index.IndexResponse;

public class LocalSet{

	public boolean isCreated(IndexResponse indexResponse) {
		return indexResponse.isCreated();
	}
}
