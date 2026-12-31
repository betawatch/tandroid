// default package

import android.text.TextUtils;
import java.util.TreeSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLEnumObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class x03 implements Runnable {
    public final /* synthetic */ int H;
    public final /* synthetic */ w03 I;
    public final /* synthetic */ sy0 J;
    public final /* synthetic */ boolean[] a;
    public final /* synthetic */ int[] b;
    public final /* synthetic */ jt6 c;
    public final /* synthetic */ String[] d;
    public final /* synthetic */ k61 e;
    public final /* synthetic */ zv3 f;
    public final /* synthetic */ TreeSet h;
    public final /* synthetic */ ov2 n;
    public final /* synthetic */ hse r;
    public final /* synthetic */ wue s;
    public final /* synthetic */ int[] w;
    public final /* synthetic */ Runnable[] x;
    public final /* synthetic */ int[] y;

    public /* synthetic */ x03(boolean[] zArr, int[] iArr, jt6 jt6Var, String[] strArr, k61 k61Var, zv3 zv3Var, TreeSet treeSet, ov2 ov2Var, hse hseVar, wue wueVar, int[] iArr2, Runnable[] runnableArr, int[] iArr3, int i, w03 w03Var, sy0 sy0Var) {
        this.a = zArr;
        this.b = iArr;
        this.c = jt6Var;
        this.d = strArr;
        this.e = k61Var;
        this.f = zv3Var;
        this.h = treeSet;
        this.n = ov2Var;
        this.r = hseVar;
        this.s = wueVar;
        this.w = iArr2;
        this.x = runnableArr;
        this.y = iArr3;
        this.H = i;
        this.I = w03Var;
        this.J = sy0Var;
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
        final k61 k61Var = this.e;
        k61Var.setLoading(false);
        k61Var.setEnabled(false);
        String charSequence = this.f.getText().toString();
        StringBuilder t = of4.t(charSequence);
        boolean a = b13.a(charSequence, "bot");
        final TreeSet treeSet = this.h;
        t.append((a || b13.c(charSequence, treeSet) != null) ? "" : "bot");
        final String sb = t.toString();
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        final ov2 ov2Var = this.n;
        if (isEmpty) {
            ov2Var.run();
            return;
        }
        int length = sb.length();
        final hse hseVar = this.r;
        final wue wueVar = this.s;
        if (length < 4 || sb.length() > 32) {
            hseVar.setText(rf6.M0(sb.length() < 4 ? 2131743067 : 2131743068, null));
            bwe.X(hseVar.getTextView(), ave.k7, wueVar);
            return;
        }
        hseVar.setText(rf6.M0(2131743079, null));
        bwe.X(hseVar.getTextView(), ave.v6, wueVar);
        final int[] iArr = this.w;
        final int i = iArr[0];
        final Runnable[] runnableArr = this.x;
        final int[] iArr2 = this.y;
        final int i2 = this.H;
        final w03 w03Var = this.I;
        final sy0 sy0Var = this.J;
        Runnable runnable = new Runnable() { // from class: s03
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
                    d1e d1eVar = new d1e();
                    final String str = sb;
                    d1eVar.username = str;
                    final int i5 = i2;
                    ConnectionsManager connectionsManager = ConnectionsManager.getInstance(i5);
                    mc mcVar = new mc(b);
                    final int[] iArr4 = iArr2;
                    final String[] strArr2 = strArr;
                    final k61 k61Var2 = k61Var;
                    final ov2 ov2Var2 = ov2Var;
                    final TreeSet treeSet2 = treeSet;
                    final w03 w03Var2 = w03Var;
                    final wue wueVar2 = wueVar;
                    final hse hseVar2 = hseVar;
                    final sy0 sy0Var2 = sy0Var;
                    iArr4[0] = connectionsManager.sendRequestTyped(d1eVar, mcVar, new rjf() { // from class: u03
                        @Override // rjf
                        public final void a(Object obj, Object obj2) {
                            TLEnumObject tLEnumObject = (TLEnumObject) obj;
                            jxb jxbVar = (jxb) obj2;
                            if (zArr2[0]) {
                                return;
                            }
                            if (i4 == iArr3[0]) {
                                iArr4[0] = -1;
                                boolean d = loa.d(flb.b, tLEnumObject);
                                String str2 = str;
                                k61 k61Var3 = k61Var2;
                                if (d) {
                                    strArr2[0] = str2;
                                    k61Var3.setEnabled(true);
                                    ov2Var2.run();
                                    return;
                                }
                                String str3 = jxbVar == null ? "USERNAME_OCCUPIED" : jxbVar.text;
                                int i6 = i5;
                                TreeSet treeSet3 = treeSet2;
                                w03 w03Var3 = w03Var2;
                                wue wueVar3 = wueVar2;
                                CharSequence d2 = b13.d(i6, str2, treeSet3, str3, w03Var3, wueVar3);
                                CharSequence M0 = d2 != null ? d2 : rf6.M0(2131751650, null);
                                hse hseVar3 = hseVar2;
                                hseVar3.setText(M0);
                                bwe.X(hseVar3.getTextView(), ave.k7, wueVar3);
                                if (d2 != null || jxbVar == null) {
                                    return;
                                }
                                k61Var3.setEnabled(true);
                                qp8.v(sy0Var2.H, wueVar3, jxbVar, false);
                            }
                        }
                    });
                }
            }
        };
        runnableArr[0] = runnable;
        pm.i3(runnable, 300L);
    }
}
