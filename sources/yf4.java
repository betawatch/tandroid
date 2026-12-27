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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class yf4 {
    public static volatile yf4[] g = new yf4[4];
    public static final Object[] h = new Object[4];
    public static df i;
    public final int a;
    public final LongSparseArray b = new LongSparseArray();
    public final LongSparseArray c = new LongSparseArray();
    public final ArrayList d = new ArrayList();
    public final g24 e = new g24((Object) this, (byte) 17);
    public boolean f;

    static {
        for (int i2 = 0; i2 < 4; i2++) {
            h[i2] = new Object();
        }
    }

    public yf4(int i2) {
        this.a = i2;
    }

    public static yf4 b(int i2) {
        yf4 yf4Var;
        yf4 yf4Var2 = g[i2];
        if (yf4Var2 != null) {
            return yf4Var2;
        }
        synchronized (h[i2]) {
            yf4Var = g[i2];
            if (yf4Var == null) {
                yf4[] yf4VarArr = g;
                yf4 yf4Var3 = new yf4(i2);
                yf4VarArr[i2] = yf4Var3;
                yf4Var = yf4Var3;
            }
        }
        return yf4Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(vh7 vh7Var, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        y4d y4dVar;
        if (!TextUtils.isEmpty(tL_textWithEntities.text)) {
            y4d y4dVar2 = new y4d();
            y4dVar2.peer = kq7.w1(this.a).n1(vh7.E0(vh7Var.k));
            y4dVar2.msg_id = vh7Var.i1();
            y4dVar2.text = tL_textWithEntities;
            y4dVar = y4dVar2;
        } else {
            if (z) {
                return;
            }
            d4d d4dVar = new d4d();
            d4dVar.peer = kq7.w1(this.a).n1(vh7.E0(vh7Var.k));
            d4dVar.msg_id = vh7Var.i1();
            y4dVar = d4dVar;
        }
        Context context = LaunchActivity.N1;
        if (context == null) {
            context = a.b;
        }
        df dfVar = new df(3, null, context);
        dfVar.r(320L);
        ConnectionsManager.getInstance(this.a).sendRequest(y4dVar, new tl1((Object) this, (Object) tL_textWithEntities, z, (Object) dfVar, (byte) 6));
    }

    public final void c(Activity activity, krd krdVar, vh7 vh7Var) {
        TLRPC.TL_textWithEntities tL_textWithEntities;
        TLRPC.Message message;
        e R = LaunchActivity.R();
        Activity X = an.X(activity);
        View currentFocus = X != null ? X.getCurrentFocus() : null;
        final byte b = 1;
        final byte b2 = 0;
        boolean z = R != null && (R.getFragmentView() instanceof b6b) && ((b6b) R.getFragmentView()).J() > an.M(20.0f);
        df[] dfVarArr = new df[1];
        AlertDialog$Builder jfVar = z ? new jf(0, krdVar, activity) : new AlertDialog$Builder(0, krdVar, activity);
        TextView[] textViewArr = new TextView[1];
        boolean z2 = vh7Var == null || (message = vh7Var.k) == null || message.factcheck == null;
        String M0 = qo6.M0(2131750775, null);
        df dfVar = jfVar.a;
        dfVar.V = M0;
        int i2 = this.a;
        int f = kq7.w1(i2).r4.n3.f();
        final uf4 uf4Var = new uf4(activity, krdVar, f, krdVar);
        uf4Var.v0 = true;
        boolean z3 = z2;
        uf4Var.setOnEditorActionListener(new vf4(this, uf4Var, f, vh7Var, z3, dfVarArr, currentFocus));
        q57.e0(i2).P(an.H0(), true);
        uf4Var.setTextSize(1, 18.0f);
        qsd.X(uf4Var, ord.d5, krdVar);
        qsd.l(uf4Var, 34, ord.Gi, krdVar);
        uf4Var.setHintText(qo6.M0(2131750772, null));
        uf4Var.setFocusable(true);
        uf4Var.setInputType(147457);
        qsd.F(uf4Var, ord.e6, ord.f6, ord.j7, krdVar);
        uf4Var.setImeOptions(6);
        uf4Var.setBackgroundDrawable(null);
        uf4Var.setPadding(0, an.M(6.0f), 0, an.M(6.0f));
        c3c V0 = vh7Var.V0();
        if (V0 != null && (tL_textWithEntities = V0.text) != null) {
            SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(tL_textWithEntities.text);
            vh7.b(valueOf, V0.text.entities, false, true, false, false, 0);
            uf4Var.setText(valueOf);
        }
        uf4Var.addTextChangedListener(new wf4(f, uf4Var, textViewArr, V0));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        linearLayout.addView(uf4Var, tzg.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        jfVar.b();
        jfVar.n(linearLayout);
        dfVar.a = an.M(292.0f);
        jfVar.j(qo6.M0(2131751277, null), new lx1(this, uf4Var, f, vh7Var, z3));
        jfVar.g(qo6.M0(2131752532, "Cancel"), new bv3((byte) 24));
        if (z) {
            i = dfVar;
            dfVarArr[0] = dfVar;
            dfVar.setOnDismissListener(new c71(currentFocus, b));
            i.setOnShowListener(new DialogInterface.OnShowListener() { // from class: tf4
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    byte b3 = b;
                    uf4 uf4Var2 = uf4Var;
                    switch (b3) {
                        case 0:
                            uf4Var2.requestFocus();
                            an.J3(uf4Var2);
                            break;
                        default:
                            uf4Var2.requestFocus();
                            an.J3(uf4Var2);
                            break;
                    }
                }
            });
            i.r(250L);
        } else {
            dfVarArr[0] = dfVar;
            dfVar.setOnDismissListener(new n1(uf4Var, (byte) 21));
            dfVarArr[0].setOnShowListener(new DialogInterface.OnShowListener() { // from class: tf4
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    byte b3 = b2;
                    uf4 uf4Var2 = uf4Var;
                    switch (b3) {
                        case 0:
                            uf4Var2.requestFocus();
                            an.J3(uf4Var2);
                            break;
                        default:
                            uf4Var2.requestFocus();
                            an.J3(uf4Var2);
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
        uf4Var.setSelection(uf4Var.getText().length());
    }
}
