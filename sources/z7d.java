// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class z7d extends cp {
    public final /* synthetic */ byte e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z7d(String str, String str2, byte b) {
        super(str, str2, (byte) 2);
        this.e = b;
    }

    @Override // dp
    public final boolean b() {
        switch (this.e) {
            case 0:
                if (!super.b() || !a8d.a("MULTI_PROCESS")) {
                    return false;
                }
                boolean z = x7d.a;
                if (a8d.b.b()) {
                    return b8d.a.getStatics().isMultiProcessEnabled();
                }
                odc.f("This method is not supported by the current version of the framework and the current WebView APK");
                return false;
            default:
                if (a8d.a("MULTI_PROFILE")) {
                    return super.b();
                }
                return false;
        }
    }
}
