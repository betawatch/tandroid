// default package

import android.app.Activity;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.m;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class wh implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;

    public /* synthetic */ wh(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = j;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Activity X;
        byte b = this.a;
        long j = this.c;
        Object obj = this.d;
        Object obj2 = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                ((bf[]) obj2)[0].dismiss();
                ((bg3) obj).run(-j);
                break;
            case 1:
                ((bf[]) obj2)[0].dismiss();
                ((bg3) obj).run(-j);
                break;
            case 2:
                final u92 u92Var = (u92) obj2;
                final boolean[] zArr = (boolean[]) obj;
                if (!zArr[0]) {
                    final bf bfVar = new bf(3, null, u92Var.getParentActivity());
                    bfVar.r(400L);
                    zArr[0] = true;
                    final boolean z = !u92Var.R.d();
                    if (u92Var.R.getCheckBox().J == null) {
                        u92Var.R.setChecked(z);
                    }
                    e17 I0 = u92Var.getMessagesController().I0();
                    final long j2 = this.c;
                    I0.j(j2, new yjf() { // from class: o92
                        @Override // yjf
                        public final void a(Object obj3) {
                            osd osdVar = (osd) obj3;
                            u92 u92Var2 = u92.this;
                            iqb iqbVar = u92Var2.B0;
                            int i = iqbVar.level;
                            int i2 = osdVar.level;
                            if (i != i2) {
                                iqbVar.level = i2;
                                u92Var2.getMessagesController().f4(false, u92Var2.B0);
                            }
                            u92Var2.R.getCheckBox().setIcon(osdVar.level < u92Var2.getMessagesController().r4.m2.f() ? R.drawable.permission_locked : 0);
                            boolean z2 = z;
                            boolean[] zArr2 = zArr;
                            bf bfVar2 = bfVar;
                            if (z2 && osdVar.level < u92Var2.getMessagesController().r4.m2.f()) {
                                u92Var2.R.setChecked(false);
                                zArr2[0] = false;
                                e17 I02 = u92Var2.getMessagesController().I0();
                                long j3 = j2;
                                I02.G(j3, osdVar, new sbf(u92Var2, bfVar2, osdVar, j3, (byte) 1));
                                return;
                            }
                            o3e o3eVar = new o3e();
                            u92Var2.getMessagesController();
                            o3eVar.channel = gg7.k1(u92Var2.B0);
                            o3eVar.enabled = z2;
                            u92Var2.R.setChecked(z2);
                            zArr2[0] = false;
                            bfVar2.dismiss();
                            u92Var2.getConnectionsManager().sendRequest(o3eVar, new x91(u92Var2, z2, (byte) 2), 64);
                        }
                    });
                    break;
                }
                break;
            case 3:
                jl3 jl3Var = (jl3) obj2;
                boolean hasUnread = ((hh3) obj).getHasUnread();
                long j3 = this.c;
                if (hasUnread) {
                    jl3Var.G4(j3);
                } else {
                    jl3Var.getMessagesController().v3(j3, null, 0L);
                }
                jl3Var.finishPreviewFragment();
                break;
            case 4:
                zw5 zw5Var = (zw5) obj2;
                Context context = (Context) obj;
                bm6 bm6Var = zw5Var.Y1;
                if ((zw5Var.f2 != null || !bm6Var.i()) && (X = pm.X(context)) != null) {
                    if (zw5Var.f2 != null) {
                        ArrayList arrayList = new ArrayList();
                        for (int i = 0; i < bm6Var.m(); i++) {
                            arrayList.add(Long.valueOf(bm6Var.j(i)));
                        }
                        rw3 rw3Var = (rw3) zw5Var.f2.b;
                        ArrayList arrayList2 = rw3Var.e;
                        arrayList2.clear();
                        arrayList2.addAll(arrayList);
                        rw3Var.l0();
                        qw3 qw3Var = rw3Var.f;
                        if (qw3Var != null) {
                            qw3Var.a();
                        }
                        zw5Var.dismiss();
                        break;
                    } else {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(X);
                        String G = rf6.G(bm6Var.m(), "AddManyMembersAlertTitle", new Object[0]);
                        bf bfVar2 = alertDialog$Builder.a;
                        bfVar2.V = G;
                        StringBuilder sb = new StringBuilder();
                        for (int i2 = 0; i2 < bm6Var.m(); i2++) {
                            s8d b22 = gg7.w1(zw5Var.a).b2(Long.valueOf(bm6Var.j(i2)));
                            if (b22 != null) {
                                if (sb.length() > 0) {
                                    sb.append(", ");
                                }
                                sb.append("**");
                                sb.append(uv2.m(0, b22.first_name, b22.last_name));
                                sb.append("**");
                            }
                        }
                        iqb O0 = gg7.w1(zw5Var.a).O0(Long.valueOf(j));
                        if (bm6Var.m() > 5) {
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(pm.X2(rf6.G(bm6Var.m(), "AddManyMembersAlertNamesText", O0.title)));
                            String format = String.format("%d", Integer.valueOf(bm6Var.m()));
                            int indexOf = TextUtils.indexOf(spannableStringBuilder, format);
                            if (indexOf >= 0) {
                                spannableStringBuilder.setSpan(new xef(pm.o()), indexOf, format.length() + indexOf, 33);
                            }
                            bfVar2.X = spannableStringBuilder;
                        } else {
                            bfVar2.X = pm.X2(rf6.a0("AddMembersAlertNamesText", null, 2131754392, sb, O0.title));
                        }
                        alertDialog$Builder.j(rf6.M0(2131754479, null), new dz4((Object) zw5Var, (byte) 18));
                        alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                        alertDialog$Builder.o();
                        break;
                    }
                }
                break;
            case 5:
                m mVar = (m) obj2;
                long longValue = ((Long) ((TextView) obj).getTag()).longValue();
                Long l = mVar.L0;
                if (l == null || longValue != l.longValue()) {
                    mVar.f[0].setText(rf6.D0().q(this.c, false, true, true, mVar.G0.invoice.currency));
                } else {
                    mVar.q0 = true;
                    mVar.f[0].setText("");
                    mVar.q0 = false;
                    mVar.L0 = 0L;
                    mVar.Z0();
                }
                EditTextBoldCursor editTextBoldCursor = mVar.f[0];
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
                break;
            default:
                zxa zxaVar = (zxa) obj2;
                String str = (String) obj;
                e R = LaunchActivity.R();
                if (R != null) {
                    uh0 uh0Var = new uh0();
                    uh0Var.a = true;
                    uh9 uh9Var = new uh9(zxaVar.R1, str, this.c, zxaVar.K0);
                    uh9Var.f = new uua(zxaVar, b2);
                    R.showAsSheet(uh9Var, uh0Var);
                    break;
                }
                break;
        }
    }
}
