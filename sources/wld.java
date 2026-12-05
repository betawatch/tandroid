// default package

import java.util.HashMap;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class wld implements q54 {
    public final /* synthetic */ byte a;
    public final HashMap b;
    public final HashMap c;

    public wld(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = new HashMap();
                this.c = new HashMap();
                break;
            case 2:
                this.b = new HashMap();
                this.c = new HashMap();
                break;
            default:
                this.b = new HashMap();
                this.c = new HashMap();
                break;
        }
    }

    @Override // q54
    public final /* bridge */ /* synthetic */ q54 a(Class cls, gx7 gx7Var) {
        byte b = this.a;
        HashMap hashMap = this.c;
        HashMap hashMap2 = this.b;
        switch (b) {
            case 0:
                hashMap2.put(cls, gx7Var);
                hashMap.remove(cls);
                break;
            case 1:
                hashMap2.put(cls, gx7Var);
                hashMap.remove(cls);
                break;
            default:
                hashMap2.put(cls, gx7Var);
                hashMap.remove(cls);
                break;
        }
        return this;
    }
}
