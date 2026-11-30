// default package

import org.telegram.messenger.a;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zib implements yr7, as7 {
    public final /* synthetic */ bjb a;

    @Override // yr7
    public final String c(int i) {
        return this.a.n[i];
    }

    @Override // as7
    public final void i(cs7 cs7Var, int i) {
        bjb bjbVar = this.a;
        bjbVar.b();
        kha.n1 = i;
        a.b.getSharedPreferences("mainconfig", 0).edit().putInt("ChatSwipeAction", kha.n1).apply();
        bjbVar.invalidate();
        try {
            cs7Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
    }
}
