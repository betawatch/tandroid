// default package

import org.telegram.messenger.a;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class wqb implements yz7, a08 {
    public final /* synthetic */ yqb a;

    @Override // yz7
    public final String b(int i) {
        return this.a.n[i];
    }

    @Override // a08
    public final void f(c08 c08Var, int i) {
        yqb yqbVar = this.a;
        yqbVar.b();
        apa.n1 = i;
        a.b.getSharedPreferences("mainconfig", 0).edit().putInt("ChatSwipeAction", apa.n1).apply();
        yqbVar.invalidate();
        try {
            c08Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }
}
