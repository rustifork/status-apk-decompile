package com.unity3d.ads.core;

/* JADX INFO: loaded from: classes3.dex */
public class WebViewAdsError implements IUnityAdsError {
    protected String _description;
    protected Object[] _errorArguments;
    private Enum _errorCategory;

    @Override // com.unity3d.ads.core.IUnityAdsError
    public int getCode() {
        return -1;
    }

    @Override // com.unity3d.ads.core.IUnityAdsError
    public String getDomain() {
        return null;
    }

    public WebViewAdsError(Enum<?> r1, String str, Object... objArr) {
        this._errorCategory = r1;
        this._description = str;
        this._errorArguments = objArr;
    }

    @Override // com.unity3d.ads.core.IUnityAdsError
    public String getDescription() {
        return this._description;
    }

    public Enum<?> getErrorCategory() {
        return this._errorCategory;
    }

    public Object[] getErrorArguments() {
        return this._errorArguments;
    }
}
