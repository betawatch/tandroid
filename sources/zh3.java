// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class zh3 implements oyb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ zh3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // oyb
    public final Object get() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                try {
                    return (pc7) ((Class) obj).getConstructor(null).newInstance(null);
                } catch (Exception e) {
                    wfa.q(e);
                    return null;
                }
            case 1:
                return (wh3) obj;
            case 2:
                return (bi3) obj;
            case 3:
                return (ij3) obj;
            case 4:
                return (ii3) obj;
            default:
                return (ir9) obj;
        }
    }
}
