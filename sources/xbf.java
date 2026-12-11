// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class xbf implements v49 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mdc b;

    public /* synthetic */ xbf(mdc mdcVar, byte b) {
        this.a = b;
        this.b = mdcVar;
    }

    @Override // v49
    public final Object get() {
        byte b = this.a;
        mdc mdcVar = this.b;
        switch (b) {
            case 0:
                return mdcVar.a("FIREBASE_ML_SDK", new x54("json"), wcf.y);
            case 1:
                return mdcVar.a("FIREBASE_ML_SDK", new x54("proto"), hm7.x);
            case 2:
                return mdcVar.a("FIREBASE_ML_SDK", new x54("json"), rrf.y);
            case 3:
                return mdcVar.a("FIREBASE_ML_SDK", new x54("proto"), wff.E);
            case 4:
                return mdcVar.a("FIREBASE_ML_SDK", new x54("json"), cl5.E);
            case 5:
                return mdcVar.a("FIREBASE_ML_SDK", new x54("proto"), pl2.E);
            case 6:
                return mdcVar.a("FIREBASE_ML_SDK", new x54("json"), rje.y);
            default:
                return mdcVar.a("FIREBASE_ML_SDK", new x54("proto"), hm7.E);
        }
    }
}
