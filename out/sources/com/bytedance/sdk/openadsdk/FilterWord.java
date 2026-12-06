package com.bytedance.sdk.openadsdk;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class FilterWord {
    private boolean EO;
    private String IlO;
    private String MY;
    private List<FilterWord> tV;

    public FilterWord(String str, String str2) {
        this.IlO = str;
        this.MY = str2;
    }

    public FilterWord() {
    }

    public String getId() {
        return this.IlO;
    }

    public void setId(String str) {
        this.IlO = str;
    }

    public String getName() {
        return this.MY;
    }

    public void setName(String str) {
        this.MY = str;
    }

    public boolean getIsSelected() {
        return this.EO;
    }

    public void setIsSelected(boolean z) {
        this.EO = z;
    }

    public List<FilterWord> getOptions() {
        return this.tV;
    }

    public void addOption(FilterWord filterWord) {
        if (filterWord == null) {
            return;
        }
        if (this.tV == null) {
            this.tV = new ArrayList();
        }
        this.tV.add(filterWord);
    }

    public boolean isValid() {
        return (TextUtils.isEmpty(this.IlO) || TextUtils.isEmpty(this.MY)) ? false : true;
    }

    public boolean hasSecondOptions() {
        List<FilterWord> list = this.tV;
        return (list == null || list.isEmpty()) ? false : true;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof FilterWord)) {
            return false;
        }
        FilterWord filterWord = (FilterWord) obj;
        return filterWord.getId().equals(getId()) && filterWord.getName().equals(getName());
    }
}
