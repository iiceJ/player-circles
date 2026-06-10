package com.playercircles;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum DiscModel
{
	SHADOW(4143, "Shadow"),
	SHADOW_POOL(49398, "Shadow Pool");

	private final int modelId;
	private final String displayName;

	@Override
	public String toString()
	{
		return displayName;
	}
}
