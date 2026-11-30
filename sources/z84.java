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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class z84 {
    public static volatile z84[] g = new z84[4];
    public static final Object[] h = new Object[4];
    public static hd i;
    public final int a;
    public final LongSparseArray b = new LongSparseArray();
    public final LongSparseArray c = new LongSparseArray();
    public final ArrayList d = new ArrayList();
    public final uw3 e = new uw3((Object) this, (byte) 12);
    public boolean f;

    static {
        for (int i2 = 0; i2 < 4; i2++) {
            h[i2] = new Object();
        }
    }

    public z84(int i2) {
        this.a = i2;
    }

    public static z84 b(int i2) {
        z84 z84Var;
        z84 z84Var2 = g[i2];
        if (z84Var2 != null) {
            return z84Var2;
        }
        synchronized (h[i2]) {
            z84Var = g[i2];
            if (z84Var == null) {
                z84[] z84VarArr = g;
                z84 z84Var3 = new z84(i2);
                z84VarArr[i2] = z84Var3;
                z84Var = z84Var3;
            }
        }
        return z84Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(y57 y57Var, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z) {
        TLRPC.TL_editFactCheck tL_editFactCheck;
        if (!TextUtils.isEmpty(tL_textWithEntities.text)) {
            TLRPC.TL_editFactCheck tL_editFactCheck2 = new TLRPC.TL_editFactCheck();
            tL_editFactCheck2.peer = ce7.s1(this.a).j1(y57.B0(y57Var.k));
            tL_editFactCheck2.msg_id = y57Var.e1();
            tL_editFactCheck2.text = tL_textWithEntities;
            tL_editFactCheck = tL_editFactCheck2;
        } else {
            if (z) {
                return;
            }
            TLRPC.TL_deleteFactCheck tL_deleteFactCheck = new TLRPC.TL_deleteFactCheck();
            tL_deleteFactCheck.peer = ce7.s1(this.a).j1(y57.B0(y57Var.k));
            tL_deleteFactCheck.msg_id = y57Var.e1();
            tL_editFactCheck = tL_deleteFactCheck;
        }
        Context context = LaunchActivity.H1;
        if (context == null) {
            context = a.b;
        }
        hd hdVar = new hd(3, null, context);
        hdVar.q(320L);
        ConnectionsManager.getInstance(this.a).sendRequest(tL_editFactCheck, new ui1((Object) this, (Object) tL_textWithEntities, z, (Object) hdVar, (byte) 6));
    }

    public final void c(Activity activity, kqb kqbVar, y57 y57Var) {
        TLRPC.TL_textWithEntities tL_textWithEntities;
        TLRPC.Message message;
        e Q = LaunchActivity.Q();
        Activity X = gl.X(activity);
        View currentFocus = X != null ? X.getCurrentFocus() : null;
        final byte b = 1;
        final byte b2 = 0;
        boolean z = Q != null && (Q.getFragmentView() instanceof jpa) && ((jpa) Q.getFragmentView()).Q() > gl.M(20.0f);
        hd[] hdVarArr = new hd[1];
        AlertDialog$Builder mdVar = z ? new md(0, kqbVar, activity) : new AlertDialog$Builder(0, kqbVar, activity);
        TextView[] textViewArr = new TextView[1];
        boolean z2 = y57Var == null || (message = y57Var.k) == null || message.factcheck == null;
        String M0 = sc6.M0(2131750809, null);
        hd hdVar = mdVar.a;
        hdVar.S = M0;
        int i2 = this.a;
        int f = ce7.s1(i2).l4.e3.f();
        final v84 v84Var = new v84(activity, kqbVar, f, kqbVar);
        v84Var.s0 = true;
        boolean z3 = z2;
        v84Var.setOnEditorActionListener(new w84(this, v84Var, f, y57Var, z3, hdVarArr, currentFocus));
        ot6.d0(i2).O(gl.G0(), true);
        v84Var.setTextSize(1, 18.0f);
        nrb.X(v84Var, pqb.j5, kqbVar);
        nrb.l(v84Var, 34, pqb.Oi, kqbVar);
        v84Var.setHintText(sc6.M0(2131750806, null));
        v84Var.setFocusable(true);
        v84Var.setInputType(147457);
        nrb.F(v84Var, pqb.k6, pqb.l6, pqb.p7, kqbVar);
        v84Var.setImeOptions(6);
        v84Var.setBackgroundDrawable(null);
        v84Var.setPadding(0, gl.M(6.0f), 0, gl.M(6.0f));
        TLRPC.TL_factCheck R0 = y57Var.R0();
        if (R0 != null && (tL_textWithEntities = R0.text) != null) {
            SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(tL_textWithEntities.text);
            y57.b(valueOf, R0.text.entities, false, true, false, false, 0);
            v84Var.setText(valueOf);
        }
        v84Var.addTextChangedListener(new x84(f, v84Var, textViewArr, R0));
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(1);
        linearLayout.addView(v84Var, que.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        mdVar.b();
        mdVar.n(linearLayout);
        hdVar.a = gl.M(292.0f);
        mdVar.j(sc6.M0(2131751311, null), new wu1(this, v84Var, f, y57Var, z3));
        mdVar.g(sc6.M0(2131752562, "Cancel"), new bv3((byte) 18));
        if (z) {
            i = hdVar;
            hdVarArr[0] = hdVar;
            hdVar.setOnDismissListener(new j41(currentFocus, (byte) 1));
            i.setOnShowListener(new DialogInterface.OnShowListener() { // from class: u84
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    byte b3 = b;
                    v84 v84Var2 = v84Var;
                    switch (b3) {
                        case 0:
                            v84Var2.requestFocus();
                            gl.F3(v84Var2);
                            break;
                        default:
                            v84Var2.requestFocus();
                            gl.F3(v84Var2);
                            break;
                    }
                }
            });
            i.q(250L);
        } else {
            hdVarArr[0] = hdVar;
            hdVar.setOnDismissListener(new o1(v84Var, (byte) 20));
            hdVarArr[0].setOnShowListener(new DialogInterface.OnShowListener() { // from class: u84
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    byte b3 = b2;
                    v84 v84Var2 = v84Var;
                    switch (b3) {
                        case 0:
                            v84Var2.requestFocus();
                            gl.F3(v84Var2);
                            break;
                        default:
                            v84Var2.requestFocus();
                            gl.F3(v84Var2);
                            break;
                    }
                }
            });
            hdVarArr[0].show();
        }
        hd hdVar2 = hdVarArr[0];
        hdVar2.k0 = false;
        View c = hdVar2.c(-1);
        if (c instanceof TextView) {
            textViewArr[0] = (TextView) c;
        }
        v84Var.setSelection(v84Var.getText().length());
    }
}
