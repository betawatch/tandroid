// default package

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class xf4 {
    public static volatile xf4[] g = new xf4[4];
    public static final Object[] h = new Object[4];
    public static df i;
    public final int a;
    public final LongSparseArray b = new LongSparseArray();
    public final LongSparseArray c = new LongSparseArray();
    public final ArrayList d = new ArrayList();
    public final f24 e = new f24((Object) this, (byte) 17);
    public boolean f;

    static {
        for (int i2 = 0; i2 < 4; i2++) {
            h[i2] = new Object();
        }
    }

    public xf4(int i2) {
        this.a = i2;
    }

    public static xf4 b(int i2) {
        xf4 xf4Var;
        xf4 xf4Var2 = g[i2];
        if (xf4Var2 != null) {
            return xf4Var2;
        }
        synchronized (h[i2]) {
            xf4Var = g[i2];
            if (xf4Var == null) {
                xf4[] xf4VarArr = g;
                xf4 xf4Var3 = new xf4(i2);
                xf4VarArr[i2] = xf4Var3;
                xf4Var = xf4Var3;
            }
        }
        return xf4Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(hh7 hh7Var, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        q3d q3dVar;
        if (!TextUtils.isEmpty(tL_textWithEntities.text)) {
            q3d q3dVar2 = new q3d();
            q3dVar2.peer = wp7.w1(this.a).n1(hh7.E0(hh7Var.k));
            q3dVar2.msg_id = hh7Var.i1();
            q3dVar2.text = tL_textWithEntities;
            q3dVar = q3dVar2;
        } else {
            if (z) {
                return;
            }
            v2d v2dVar = new v2d();
            v2dVar.peer = wp7.w1(this.a).n1(hh7.E0(hh7Var.k));
            v2dVar.msg_id = hh7Var.i1();
            q3dVar = v2dVar;
        }
        Context context = LaunchActivity.N1;
        if (context == null) {
            context = a.b;
        }
        df dfVar = new df(3, null, context);
        dfVar.r(320L);
        ConnectionsManager.getInstance(this.a).sendRequest(q3dVar, new sl1((Object) this, (Object) tL_textWithEntities, z, (Object) dfVar, (byte) 6));
    }

    public final void c(Activity activity, bqd bqdVar, hh7 hh7Var) {
        TLRPC.TL_textWithEntities tL_textWithEntities;
        TLRPC.Message message;
        e R = LaunchActivity.R();
        Activity X = an.X(activity);
        View currentFocus = X != null ? X.getCurrentFocus() : null;
        final byte b = 1;
        final byte b2 = 0;
        boolean z = R != null && (R.getFragmentView() instanceof c5b) && ((c5b) R.getFragmentView()).J() > an.M(20.0f);
        df[] dfVarArr = new df[1];
        AlertDialog$Builder jfVar = z ? new jf(0, bqdVar, activity) : new AlertDialog$Builder(0, bqdVar, activity);
        TextView[] textViewArr = new TextView[1];
        boolean z2 = hh7Var == null || (message = hh7Var.k) == null || message.factcheck == null;
        String M0 = oo6.M0(2131750775, null);
        df dfVar = jfVar.a;
        dfVar.V = M0;
        int i2 = this.a;
        int f = wp7.w1(i2).r4.m3.f();
        final tf4 tf4Var = new tf4(activity, bqdVar, f, bqdVar);
        tf4Var.v0 = true;
        boolean z3 = z2;
        tf4Var.setOnEditorActionListener(new uf4(this, tf4Var, f, hh7Var, z3, dfVarArr, currentFocus));
        c57.e0(i2).P(an.H0(), true);
        tf4Var.setTextSize(1, 18.0f);
        hrd.X(tf4Var, fqd.d5, bqdVar);
        hrd.l(tf4Var, 34, fqd.Gi, bqdVar);
        tf4Var.setHintText(oo6.M0(2131750772, null));
        tf4Var.setFocusable(true);
        tf4Var.setInputType(147457);
        hrd.F(tf4Var, fqd.e6, fqd.f6, fqd.j7, bqdVar);
        tf4Var.setImeOptions(6);
        tf4Var.setBackgroundDrawable(null);
        tf4Var.setPadding(0, an.M(6.0f), 0, an.M(6.0f));
        v1c V0 = hh7Var.V0();
        if (V0 != null && (tL_textWithEntities = V0.text) != null) {
            SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(tL_textWithEntities.text);
            hh7.b(valueOf, V0.text.entities, false, true, false, false, 0);
            tf4Var.setText(valueOf);
        }
        tf4Var.addTextChangedListener(new vf4(f, tf4Var, textViewArr, V0));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        linearLayout.addView(tf4Var, hyg.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        jfVar.b();
        jfVar.n(linearLayout);
        dfVar.a = an.M(292.0f);
        jfVar.j(oo6.M0(2131751277, null), new kx1(this, tf4Var, f, hh7Var, z3));
        jfVar.g(oo6.M0(2131752532, "Cancel"), new av3((byte) 25));
        if (z) {
            i = dfVar;
            dfVarArr[0] = dfVar;
            dfVar.setOnDismissListener(new b71(currentFocus, b));
            i.setOnShowListener(new DialogInterface.OnShowListener() { // from class: sf4
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    byte b3 = b;
                    tf4 tf4Var2 = tf4Var;
                    switch (b3) {
                        case 0:
                            tf4Var2.requestFocus();
                            an.J3(tf4Var2);
                            break;
                        default:
                            tf4Var2.requestFocus();
                            an.J3(tf4Var2);
                            break;
                    }
                }
            });
            i.r(250L);
        } else {
            dfVarArr[0] = dfVar;
            dfVar.setOnDismissListener(new n1(tf4Var, (byte) 21));
            dfVarArr[0].setOnShowListener(new DialogInterface.OnShowListener() { // from class: sf4
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    byte b3 = b2;
                    tf4 tf4Var2 = tf4Var;
                    switch (b3) {
                        case 0:
                            tf4Var2.requestFocus();
                            an.J3(tf4Var2);
                            break;
                        default:
                            tf4Var2.requestFocus();
                            an.J3(tf4Var2);
                            break;
                    }
                }
            });
            dfVarArr[0].show();
        }
        df dfVar2 = dfVarArr[0];
        dfVar2.n0 = false;
        View d = dfVar2.d(-1);
        if (d instanceof TextView) {
            textViewArr[0] = (TextView) d;
        }
        tf4Var.setSelection(tf4Var.getText().length());
    }
}
