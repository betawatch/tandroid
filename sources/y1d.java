// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class y1d extends bo {
    public final /* synthetic */ byte e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y1d(String str, String str2, byte b) {
        super(str, str2, (byte) 2);
        this.e = b;
    }

    @Override // co
    public final boolean b() {
        switch (this.e) {
            case 0:
                if (!super.b() || !z1d.a("MULTI_PROCESS")) {
                    return false;
                }
                boolean z = w1d.a;
                if (z1d.b.b()) {
                    return a2d.a.getStatics().isMultiProcessEnabled();
                }
                n1d.c("This method is not supported by the current version of the framework and the current WebView APK");
                return false;
            default:
                if (z1d.a("MULTI_PROFILE")) {
                    return super.b();
                }
                return false;
        }
    }
}
