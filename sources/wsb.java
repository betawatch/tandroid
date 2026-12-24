// default package

import org.telegram.messenger.a;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wsb implements qz7, sz7 {
    public final /* synthetic */ ysb a;

    @Override // qz7
    public final String c(int i) {
        return this.a.n[i];
    }

    @Override // sz7
    public final void e(uz7 uz7Var, int i) {
        ysb ysbVar = this.a;
        ysbVar.b();
        hqa.o1 = i;
        a.b.getSharedPreferences("mainconfig", 0).edit().putInt("ChatSwipeAction", hqa.o1).apply();
        ysbVar.invalidate();
        try {
            uz7Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }
}
