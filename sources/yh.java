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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class yh implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;

    public /* synthetic */ yh(Object obj, Object obj2, long j, byte b) {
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
                ((ye3) obj).run(-j);
                break;
            case 1:
                ((bf[]) obj2)[0].dismiss();
                ((ye3) obj).run(-j);
                break;
            case 2:
                final b92 b92Var = (b92) obj2;
                final boolean[] zArr = (boolean[]) obj;
                if (!zArr[0]) {
                    final bf bfVar = new bf(3, null, b92Var.getParentActivity());
                    bfVar.r(400L);
                    zArr[0] = true;
                    final boolean z = !b92Var.R.d();
                    if (b92Var.R.getCheckBox().J == null) {
                        b92Var.R.setChecked(z);
                    }
                    xy6 I0 = b92Var.getMessagesController().I0();
                    final long j2 = this.c;
                    I0.B(j2, new xjf() { // from class: v82
                        @Override // xjf
                        public final void a(Object obj3) {
                            usd usdVar = (usd) obj3;
                            b92 b92Var2 = b92.this;
                            jlb jlbVar = b92Var2.B0;
                            int i = jlbVar.level;
                            int i2 = usdVar.level;
                            if (i != i2) {
                                jlbVar.level = i2;
                                b92Var2.getMessagesController().f4(false, b92Var2.B0);
                            }
                            b92Var2.R.getCheckBox().setIcon(usdVar.level < b92Var2.getMessagesController().r4.m2.f() ? R.drawable.permission_locked : 0);
                            boolean z2 = z;
                            boolean[] zArr2 = zArr;
                            bf bfVar2 = bfVar;
                            if (z2 && usdVar.level < b92Var2.getMessagesController().r4.m2.f()) {
                                b92Var2.R.setChecked(false);
                                zArr2[0] = false;
                                xy6 I02 = b92Var2.getMessagesController().I0();
                                long j3 = j2;
                                I02.W(j3, usdVar, new tbf((Object) b92Var2, (Object) bfVar2, (Object) usdVar, j3, (byte) 1));
                                return;
                            }
                            t3e t3eVar = new t3e();
                            b92Var2.getMessagesController();
                            t3eVar.channel = rd7.k1(b92Var2.B0);
                            t3eVar.enabled = z2;
                            b92Var2.R.setChecked(z2);
                            zArr2[0] = false;
                            bfVar2.dismiss();
                            b92Var2.getConnectionsManager().sendRequest(t3eVar, new r91(b92Var2, z2, (byte) 2), 64);
                        }
                    });
                    break;
                }
                break;
            case 3:
                dk3 dk3Var = (dk3) obj2;
                boolean hasUnread = ((fg3) obj).getHasUnread();
                long j3 = this.c;
                if (hasUnread) {
                    dk3Var.G4(j3);
                } else {
                    dk3Var.getMessagesController().v3(j3, null, 0L);
                }
                dk3Var.finishPreviewFragment();
                break;
            case 4:
                xu5 xu5Var = (xu5) obj2;
                Context context = (Context) obj;
                xj6 xj6Var = xu5Var.Y1;
                if ((xu5Var.f2 != null || !xj6Var.i()) && (X = pm.X(context)) != null) {
                    if (xu5Var.f2 != null) {
                        ArrayList arrayList = new ArrayList();
                        for (int i = 0; i < xj6Var.m(); i++) {
                            arrayList.add(Long.valueOf(xj6Var.j(i)));
                        }
                        gv3 gv3Var = (gv3) xu5Var.f2.b;
                        ArrayList arrayList2 = gv3Var.e;
                        arrayList2.clear();
                        arrayList2.addAll(arrayList);
                        gv3Var.k0();
                        fv3 fv3Var = gv3Var.f;
                        if (fv3Var != null) {
                            fv3Var.a();
                        }
                        xu5Var.dismiss();
                        break;
                    } else {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(X);
                        String G = md6.G(xj6Var.m(), "AddManyMembersAlertTitle", new Object[0]);
                        bf bfVar2 = alertDialog$Builder.a;
                        bfVar2.V = G;
                        StringBuilder sb = new StringBuilder();
                        for (int i2 = 0; i2 < xj6Var.m(); i2++) {
                            w8d b22 = rd7.w1(xu5Var.a).b2(Long.valueOf(xj6Var.j(i2)));
                            if (b22 != null) {
                                if (sb.length() > 0) {
                                    sb.append(", ");
                                }
                                sb.append("**");
                                sb.append(wu2.m(0, b22.first_name, b22.last_name));
                                sb.append("**");
                            }
                        }
                        jlb O0 = rd7.w1(xu5Var.a).O0(Long.valueOf(j));
                        if (xj6Var.m() > 5) {
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(pm.X2(md6.G(xj6Var.m(), "AddManyMembersAlertNamesText", O0.title)));
                            String format = String.format("%d", Integer.valueOf(xj6Var.m()));
                            int indexOf = TextUtils.indexOf(spannableStringBuilder, format);
                            if (indexOf >= 0) {
                                spannableStringBuilder.setSpan(new wef(pm.o()), indexOf, format.length() + indexOf, 33);
                            }
                            bfVar2.X = spannableStringBuilder;
                        } else {
                            bfVar2.X = pm.X2(md6.a0("AddMembersAlertNamesText", null, 2131754392, sb, O0.title));
                        }
                        alertDialog$Builder.j(md6.M0(2131754479, null), new ix4((Object) xu5Var, (byte) 18));
                        alertDialog$Builder.g(md6.M0(2131752532, null), null);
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
                    mVar.f[0].setText(md6.D0().q(this.c, false, true, true, mVar.G0.invoice.currency));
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
                bta btaVar = (bta) obj2;
                String str = (String) obj;
                e R = LaunchActivity.R();
                if (R != null) {
                    th0 th0Var = new th0();
                    th0Var.a = true;
                    zd9 zd9Var = new zd9(btaVar.R1, str, this.c, btaVar.K0);
                    zd9Var.f = new ypa(btaVar, b2);
                    R.showAsSheet(zd9Var, th0Var);
                    break;
                }
                break;
        }
    }
}
