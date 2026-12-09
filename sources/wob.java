// default package

import org.telegram.messenger.a;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wob implements xx7, zx7 {
    public final /* synthetic */ yob a;

    @Override // xx7
    public final String d(int i) {
        return this.a.n[i];
    }

    @Override // zx7
    public final void i(by7 by7Var, int i) {
        yob yobVar = this.a;
        yobVar.b();
        bna.m1 = i;
        a.b.getSharedPreferences("mainconfig", 0).edit().putInt("ChatSwipeAction", bna.m1).apply();
        yobVar.invalidate();
        try {
            by7Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }
}
