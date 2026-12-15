// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class zdf implements a69 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mfc b;

    public /* synthetic */ zdf(mfc mfcVar, byte b) {
        this.a = b;
        this.b = mfcVar;
    }

    @Override // a69
    public final Object get() {
        byte b = this.a;
        mfc mfcVar = this.b;
        switch (b) {
            case 0:
                return mfcVar.a("FIREBASE_ML_SDK", new n64("json"), yef.y);
            case 1:
                return mfcVar.a("FIREBASE_ML_SDK", new n64("proto"), hn7.x);
            case 2:
                return mfcVar.a("FIREBASE_ML_SDK", new n64("json"), utf.y);
            case 3:
                return mfcVar.a("FIREBASE_ML_SDK", new n64("proto"), yhf.E);
            case 4:
                return mfcVar.a("FIREBASE_ML_SDK", new n64("json"), zl5.E);
            case 5:
                return mfcVar.a("FIREBASE_ML_SDK", new n64("proto"), bm2.E);
            case 6:
                return mfcVar.a("FIREBASE_ML_SDK", new n64("json"), ule.y);
            default:
                return mfcVar.a("FIREBASE_ML_SDK", new n64("proto"), hn7.E);
        }
    }
}
