// default package

import android.text.TextUtils;
import java.util.TreeSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y03 implements Runnable {
    public final /* synthetic */ int E;
    public final /* synthetic */ yd F;
    public final /* synthetic */ nx0 G;
    public final /* synthetic */ boolean[] a;
    public final /* synthetic */ int[] b;
    public final /* synthetic */ kq6 c;
    public final /* synthetic */ String[] d;
    public final /* synthetic */ d51 e;
    public final /* synthetic */ ju3 f;
    public final /* synthetic */ TreeSet h;
    public final /* synthetic */ lv2 n;
    public final /* synthetic */ xnb r;
    public final /* synthetic */ kqb s;
    public final /* synthetic */ int[] w;
    public final /* synthetic */ Runnable[] x;
    public final /* synthetic */ int[] y;

    public /* synthetic */ y03(boolean[] zArr, int[] iArr, kq6 kq6Var, String[] strArr, d51 d51Var, ju3 ju3Var, TreeSet treeSet, lv2 lv2Var, xnb xnbVar, kqb kqbVar, int[] iArr2, Runnable[] runnableArr, int[] iArr3, int i, yd ydVar, nx0 nx0Var) {
        this.a = zArr;
        this.b = iArr;
        this.c = kq6Var;
        this.d = strArr;
        this.e = d51Var;
        this.f = ju3Var;
        this.h = treeSet;
        this.n = lv2Var;
        this.r = xnbVar;
        this.s = kqbVar;
        this.w = iArr2;
        this.x = runnableArr;
        this.y = iArr3;
        this.E = i;
        this.F = ydVar;
        this.G = nx0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        final boolean[] zArr = this.a;
        if (zArr[0] || this.b[0] >= 0) {
            return;
        }
        this.c.run();
        final String[] strArr = this.d;
        strArr[0] = null;
        final d51 d51Var = this.e;
        d51Var.setLoading(false);
        d51Var.setEnabled(false);
        String charSequence = this.f.getText().toString();
        StringBuilder r = me4.r(charSequence);
        boolean a = c13.a(charSequence, "bot");
        final TreeSet treeSet = this.h;
        r.append((a || c13.c(charSequence, treeSet) != null) ? "" : "bot");
        final String sb = r.toString();
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        final lv2 lv2Var = this.n;
        if (isEmpty) {
            lv2Var.run();
            return;
        }
        int length = sb.length();
        final xnb xnbVar = this.r;
        final kqb kqbVar = this.s;
        if (length < 4 || sb.length() > 32) {
            xnbVar.setText(sc6.M0(sb.length() < 4 ? 2131743301 : 2131743302, null));
            nrb.X(xnbVar.getTextView(), pqb.q7, kqbVar);
            return;
        }
        xnbVar.setText(sc6.M0(2131743313, null));
        nrb.X(xnbVar.getTextView(), pqb.B6, kqbVar);
        final int[] iArr = this.w;
        final int i = iArr[0];
        final Runnable[] runnableArr = this.x;
        final int[] iArr2 = this.y;
        final int i2 = this.E;
        final yd ydVar = this.F;
        final nx0 nx0Var = this.G;
        Runnable runnable = new Runnable() { // from class: u03
            @Override // java.lang.Runnable
            public final void run() {
                byte b = 0;
                runnableArr[0] = null;
                final boolean[] zArr2 = zArr;
                if (zArr2[0]) {
                    return;
                }
                final int[] iArr3 = iArr;
                int i3 = iArr3[0];
                final int i4 = i;
                if (i4 == i3) {
                    TL_bots.checkUsername checkusername = new TL_bots.checkUsername();
                    final String str = sb;
                    checkusername.username = str;
                    final int i5 = i2;
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i5);
                    hc hcVar = new hc(b);
                    final int[] iArr4 = iArr2;
                    final String[] strArr2 = strArr;
                    final d51 d51Var2 = d51Var;
                    final lv2 lv2Var2 = lv2Var;
                    final TreeSet treeSet2 = treeSet;
                    final yd ydVar2 = ydVar;
                    final kqb kqbVar2 = kqbVar;
                    final xnb xnbVar2 = xnbVar;
                    final nx0 nx0Var2 = nx0Var;
                    iArr4[0] = connectionsManager.sendRequestTyped(checkusername, hcVar, new zec() { // from class: w03
                        @Override // zec
                        public final void a(Object obj, Object obj2) {
                            TLRPC.Bool bool = (TLRPC.Bool) obj;
                            TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                            if (zArr2[0]) {
                                return;
                            }
                            if (i4 == iArr3[0]) {
                                iArr4[0] = -1;
                                boolean z = bool instanceof TLRPC.TL_boolTrue;
                                String str2 = str;
                                d51 d51Var3 = d51Var2;
                                if (z) {
                                    strArr2[0] = str2;
                                    d51Var3.setEnabled(true);
                                    lv2Var2.run();
                                    return;
                                }
                                String str3 = tL_error == null ? "USERNAME_OCCUPIED" : tL_error.text;
                                int i6 = i5;
                                TreeSet treeSet3 = treeSet2;
                                yd ydVar3 = ydVar2;
                                kqb kqbVar3 = kqbVar2;
                                CharSequence d = c13.d(i6, str2, treeSet3, str3, ydVar3, kqbVar3);
                                CharSequence M0 = d != null ? d : sc6.M0(2131751684, null);
                                xnb xnbVar3 = xnbVar2;
                                xnbVar3.setText(M0);
                                nrb.X(xnbVar3.getTextView(), pqb.q7, kqbVar3);
                                if (d != null || tL_error == null) {
                                    return;
                                }
                                d51Var3.setEnabled(true);
                                km8.u(nx0Var2.F, kqbVar3, tL_error, false);
                            }
                        }
                    });
                }
            }
        };
        runnableArr[0] = runnable;
        gl.e3(runnable, 300L);
    }
}
