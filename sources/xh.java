// default package

import android.app.Activity;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.p;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xh implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;

    public /* synthetic */ xh(Object obj, Object obj2, long j, byte b) {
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
                ((df[]) obj2)[0].dismiss();
                ((mk3) obj).run(-j);
                break;
            case 1:
                ((df[]) obj2)[0].dismiss();
                ((mk3) obj).run(-j);
                break;
            case 2:
                final bd2 bd2Var = (bd2) obj2;
                final boolean[] zArr = (boolean[]) obj;
                if (!zArr[0]) {
                    final df dfVar = new df(3, null, bd2Var.getParentActivity());
                    dfVar.r(400L);
                    zArr[0] = true;
                    final boolean z = !bd2Var.R.d();
                    if (bd2Var.R.getCheckBox().J == null) {
                        bd2Var.R.setChecked(z);
                    }
                    uj1 I0 = bd2Var.getMessagesController().I0();
                    final long j2 = this.c;
                    I0.a(j2, new ege() { // from class: vc2
                        @Override // ege
                        public final void a(Object obj3) {
                            goc gocVar = (goc) obj3;
                            bd2 bd2Var2 = bd2.this;
                            TLRPC.Chat chat = bd2Var2.B0;
                            int i = chat.level;
                            int i2 = gocVar.level;
                            if (i != i2) {
                                chat.level = i2;
                                bd2Var2.getMessagesController().h4(bd2Var2.B0, false);
                            }
                            bd2Var2.R.getCheckBox().setIcon(gocVar.level < bd2Var2.getMessagesController().r4.k2.f() ? R.drawable.permission_locked : 0);
                            boolean z2 = z;
                            boolean[] zArr2 = zArr;
                            df dfVar2 = dfVar;
                            if (z2 && gocVar.level < bd2Var2.getMessagesController().r4.k2.f()) {
                                bd2Var2.R.setChecked(false);
                                zArr2[0] = false;
                                uj1 I02 = bd2Var2.getMessagesController().I0();
                                long j3 = j2;
                                I02.b(j3, gocVar, new p7e(bd2Var2, dfVar2, gocVar, j3, (byte) 1));
                                return;
                            }
                            gyc gycVar = new gyc();
                            bd2Var2.getMessagesController();
                            gycVar.channel = wp7.k1(bd2Var2.B0);
                            gycVar.enabled = z2;
                            bd2Var2.R.setChecked(z2);
                            zArr2[0] = false;
                            dfVar2.dismiss();
                            bd2Var2.getConnectionsManager().sendRequest(gycVar, new ob1((byte) 2, bd2Var2, z2), 64);
                        }
                    });
                    break;
                }
                break;
            case 3:
                yp3 yp3Var = (yp3) obj2;
                boolean hasUnread = ((ul3) obj).getHasUnread();
                long j3 = this.c;
                if (hasUnread) {
                    yp3Var.G4(j3);
                } else {
                    yp3Var.getMessagesController().x3(j3, null, 0L);
                }
                yp3Var.finishPreviewFragment();
                break;
            case 4:
                a66 a66Var = (a66) obj2;
                Context context = (Context) obj;
                dv6 dv6Var = a66Var.Y1;
                if ((a66Var.f2 != null || !dv6Var.i()) && (X = an.X(context)) != null) {
                    if (a66Var.f2 != null) {
                        ArrayList arrayList = new ArrayList();
                        for (int i = 0; i < dv6Var.m(); i++) {
                            arrayList.add(Long.valueOf(dv6Var.j(i)));
                        }
                        i14 i14Var = (i14) a66Var.f2.b;
                        ArrayList arrayList2 = i14Var.e;
                        arrayList2.clear();
                        arrayList2.addAll(arrayList);
                        i14Var.m0();
                        h14 h14Var = i14Var.f;
                        if (h14Var != null) {
                            h14Var.a();
                        }
                        a66Var.dismiss();
                        break;
                    } else {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(X);
                        String G = oo6.G(dv6Var.m(), "AddManyMembersAlertTitle", new Object[0]);
                        df dfVar2 = alertDialog$Builder.a;
                        dfVar2.V = G;
                        StringBuilder sb = new StringBuilder();
                        for (int i2 = 0; i2 < dv6Var.m(); i2++) {
                            TLRPC.User b22 = wp7.w1(a66Var.a).b2(Long.valueOf(dv6Var.j(i2)));
                            if (b22 != null) {
                                if (sb.length() > 0) {
                                    sb.append(", ");
                                }
                                sb.append("**");
                                sb.append(a03.m(0, b22.first_name, b22.last_name));
                                sb.append("**");
                            }
                        }
                        TLRPC.Chat O0 = wp7.w1(a66Var.a).O0(Long.valueOf(j));
                        if (dv6Var.m() > 5) {
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(an.X2(oo6.G(dv6Var.m(), "AddManyMembersAlertNamesText", O0.title)));
                            String format = String.format("%d", Integer.valueOf(dv6Var.m()));
                            int indexOf = TextUtils.indexOf(spannableStringBuilder, format);
                            if (indexOf >= 0) {
                                spannableStringBuilder.setSpan(new wae(an.o()), indexOf, format.length() + indexOf, 33);
                            }
                            dfVar2.X = spannableStringBuilder;
                        } else {
                            dfVar2.X = an.X2(oo6.a0("AddMembersAlertNamesText", null, 2131754392, sb, O0.title));
                        }
                        alertDialog$Builder.j(oo6.M0(2131754479, null), new s55((Object) a66Var, (byte) 18));
                        alertDialog$Builder.g(oo6.M0(2131752532, null), null);
                        alertDialog$Builder.o();
                        break;
                    }
                }
                break;
            case 5:
                p pVar = (p) obj2;
                long longValue = ((Long) ((TextView) obj).getTag()).longValue();
                Long l = pVar.L0;
                if (l == null || longValue != l.longValue()) {
                    pVar.f[0].setText(oo6.D0().q(this.c, false, true, true, pVar.G0.invoice.currency));
                } else {
                    pVar.q0 = true;
                    pVar.f[0].setText("");
                    pVar.q0 = false;
                    pVar.L0 = 0L;
                    pVar.Z0();
                }
                EditTextBoldCursor editTextBoldCursor = pVar.f[0];
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
                break;
            default:
                hdb hdbVar = (hdb) obj2;
                String str = (String) obj;
                e R = LaunchActivity.R();
                if (R != null) {
                    ti0 ti0Var = new ti0();
                    ti0Var.a = true;
                    vt9 vt9Var = new vt9(hdbVar.R1, str, this.c, hdbVar.K0);
                    vt9Var.f = new q9b(hdbVar, b2);
                    R.showAsSheet(vt9Var, ti0Var);
                    break;
                }
                break;
        }
    }
}
