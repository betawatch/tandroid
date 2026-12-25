// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class vld extends eq {
    public final /* synthetic */ byte e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vld(String str, String str2, byte b) {
        super(str, str2, (byte) 2);
        this.e = b;
    }

    @Override // fq
    public final boolean b() {
        switch (this.e) {
            case 0:
                if (!super.b() || !wld.a("MULTI_PROCESS")) {
                    return false;
                }
                boolean z = tld.a;
                if (wld.b.b()) {
                    return xld.a.getStatics().isMultiProcessEnabled();
                }
                bid.c("This method is not supported by the current version of the framework and the current WebView APK");
                return false;
            default:
                if (wld.a("MULTI_PROFILE")) {
                    return super.b();
                }
                return false;
        }
    }
}
