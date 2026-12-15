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
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.p;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xg implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;

    public /* synthetic */ xg(Object obj, Object obj2, long j, byte b) {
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
                ((de[]) obj2)[0].dismiss();
                ((ch3) obj).run(-j);
                break;
            case 1:
                ((de[]) obj2)[0].dismiss();
                ((ch3) obj).run(-j);
                break;
            case 2:
                final fb2 fb2Var = (fb2) obj2;
                final boolean[] zArr = (boolean[]) obj;
                if (!zArr[0]) {
                    final de deVar = new de(3, null, fb2Var.getParentActivity());
                    deVar.r(400L);
                    zArr[0] = true;
                    final boolean z = !fb2Var.N.d();
                    if (fb2Var.N.getCheckBox().G == null) {
                        fb2Var.N.setChecked(z);
                    }
                    ji1 G0 = fb2Var.getMessagesController().G0();
                    final long j2 = this.c;
                    G0.a(j2, new zmc() { // from class: ab2
                        @Override // zmc
                        public final void a(Object obj3) {
                            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj3;
                            fb2 fb2Var2 = fb2.this;
                            TLRPC.Chat chat = fb2Var2.x0;
                            int i = chat.level;
                            int i2 = tL_premium_boostsStatus.level;
                            if (i != i2) {
                                chat.level = i2;
                                fb2Var2.getMessagesController().b4(fb2Var2.x0, false);
                            }
                            fb2Var2.N.getCheckBox().setIcon(tL_premium_boostsStatus.level < fb2Var2.getMessagesController().n4.d2.f() ? R.drawable.permission_locked : 0);
                            boolean z2 = z;
                            boolean[] zArr2 = zArr;
                            de deVar2 = deVar;
                            if (z2 && tL_premium_boostsStatus.level < fb2Var2.getMessagesController().n4.d2.f()) {
                                fb2Var2.N.setChecked(false);
                                zArr2[0] = false;
                                ji1 G02 = fb2Var2.getMessagesController().G0();
                                long j3 = j2;
                                G02.b(j3, tL_premium_boostsStatus, new zec(fb2Var2, deVar2, tL_premium_boostsStatus, j3, (byte) 1));
                                return;
                            }
                            TLRPC.TL_channels_toggleAutotranslation tL_channels_toggleAutotranslation = new TLRPC.TL_channels_toggleAutotranslation();
                            fb2Var2.getMessagesController();
                            tL_channels_toggleAutotranslation.channel = mj7.i1(fb2Var2.x0);
                            tL_channels_toggleAutotranslation.enabled = z2;
                            fb2Var2.N.setChecked(z2);
                            zArr2[0] = false;
                            deVar2.dismiss();
                            fb2Var2.getConnectionsManager().sendRequest(tL_channels_toggleAutotranslation, new fa1((byte) 2, fb2Var2, z2), 64);
                        }
                    });
                    break;
                }
                break;
            case 3:
                om3 om3Var = (om3) obj2;
                boolean hasUnread = ((ki3) obj).getHasUnread();
                long j3 = this.c;
                if (hasUnread) {
                    om3Var.z4(j3);
                } else {
                    om3Var.getMessagesController().s3(j3, null, 0L);
                }
                om3Var.finishPreviewFragment();
                break;
            case 4:
                xz5 xz5Var = (xz5) obj2;
                Context context = (Context) obj;
                uo6 uo6Var = xz5Var.V1;
                if ((xz5Var.c2 != null || !uo6Var.i()) && (X = bm.X(context)) != null) {
                    if (xz5Var.c2 != null) {
                        ArrayList arrayList = new ArrayList();
                        for (int i = 0; i < uo6Var.m(); i++) {
                            arrayList.add(Long.valueOf(uo6Var.j(i)));
                        }
                        ux3 ux3Var = (ux3) xz5Var.c2.b;
                        ArrayList arrayList2 = ux3Var.e;
                        arrayList2.clear();
                        arrayList2.addAll(arrayList);
                        ux3Var.f0();
                        tx3 tx3Var = ux3Var.f;
                        if (tx3Var != null) {
                            tx3Var.a();
                        }
                        xz5Var.dismiss();
                        break;
                    } else {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(X);
                        String G = ii6.G(uo6Var.m(), "AddManyMembersAlertTitle", new Object[0]);
                        de deVar2 = alertDialog$Builder.a;
                        deVar2.S = G;
                        StringBuilder sb = new StringBuilder();
                        for (int i2 = 0; i2 < uo6Var.m(); i2++) {
                            TLRPC.User X1 = mj7.s1(xz5Var.a).X1(Long.valueOf(uo6Var.j(i2)));
                            if (X1 != null) {
                                if (sb.length() > 0) {
                                    sb.append(", ");
                                }
                                sb.append("**");
                                sb.append(by2.m(0, X1.first_name, X1.last_name));
                                sb.append("**");
                            }
                        }
                        TLRPC.Chat M0 = mj7.s1(xz5Var.a).M0(Long.valueOf(j));
                        if (uo6Var.m() > 5) {
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(bm.V2(ii6.G(uo6Var.m(), "AddManyMembersAlertNamesText", M0.title)));
                            String format = String.format("%d", Integer.valueOf(uo6Var.m()));
                            int indexOf = TextUtils.indexOf(spannableStringBuilder, format);
                            if (indexOf >= 0) {
                                spannableStringBuilder.setSpan(new fic(bm.o()), indexOf, format.length() + indexOf, 33);
                            }
                            deVar2.U = spannableStringBuilder;
                        } else {
                            deVar2.U = bm.V2(ii6.a0("AddMembersAlertNamesText", null, 2131754392, sb, M0.title));
                        }
                        alertDialog$Builder.j(ii6.M0(2131754479, null), new a65((Object) xz5Var, (byte) 14));
                        alertDialog$Builder.g(ii6.M0(2131752564, null), null);
                        alertDialog$Builder.o();
                        break;
                    }
                }
                break;
            case 5:
                p pVar = (p) obj2;
                long longValue = ((Long) ((TextView) obj).getTag()).longValue();
                Long l = pVar.I0;
                if (l == null || longValue != l.longValue()) {
                    pVar.f[0].setText(ii6.D0().q(this.c, false, true, true, pVar.D0.invoice.currency));
                } else {
                    pVar.n0 = true;
                    pVar.f[0].setText("");
                    pVar.n0 = false;
                    pVar.I0 = 0L;
                    pVar.S0();
                }
                EditTextBoldCursor editTextBoldCursor = pVar.f[0];
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
                break;
            default:
                t4b t4bVar = (t4b) obj2;
                String str = (String) obj;
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    kh0 kh0Var = new kh0();
                    kh0Var.a = true;
                    im9 im9Var = new im9(t4bVar.O1, str, this.c, t4bVar.H0);
                    im9Var.f = new e1b(t4bVar, b2);
                    Q.showAsSheet(im9Var, kh0Var);
                    break;
                }
                break;
        }
    }
}
