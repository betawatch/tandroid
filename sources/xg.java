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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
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
                ((rg3) obj).run(-j);
                break;
            case 1:
                ((de[]) obj2)[0].dismiss();
                ((rg3) obj).run(-j);
                break;
            case 2:
                final eb2 eb2Var = (eb2) obj2;
                final boolean[] zArr = (boolean[]) obj;
                if (!zArr[0]) {
                    final de deVar = new de(3, null, eb2Var.getParentActivity());
                    deVar.r(400L);
                    zArr[0] = true;
                    final boolean z = !eb2Var.N.d();
                    if (eb2Var.N.getCheckBox().G == null) {
                        eb2Var.N.setChecked(z);
                    }
                    ii1 G0 = eb2Var.getMessagesController().G0();
                    final long j2 = this.c;
                    G0.a(j2, new glc() { // from class: za2
                        @Override // glc
                        public final void a(Object obj3) {
                            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj3;
                            eb2 eb2Var2 = eb2.this;
                            TLRPC.Chat chat = eb2Var2.x0;
                            int i = chat.level;
                            int i2 = tL_premium_boostsStatus.level;
                            if (i != i2) {
                                chat.level = i2;
                                eb2Var2.getMessagesController().b4(eb2Var2.x0, false);
                            }
                            eb2Var2.N.getCheckBox().setIcon(tL_premium_boostsStatus.level < eb2Var2.getMessagesController().n4.f2.f() ? R.drawable.permission_locked : 0);
                            boolean z2 = z;
                            boolean[] zArr2 = zArr;
                            de deVar2 = deVar;
                            if (z2 && tL_premium_boostsStatus.level < eb2Var2.getMessagesController().n4.f2.f()) {
                                eb2Var2.N.setChecked(false);
                                zArr2[0] = false;
                                ii1 G02 = eb2Var2.getMessagesController().G0();
                                long j3 = j2;
                                G02.b(j3, tL_premium_boostsStatus, new ddc(eb2Var2, deVar2, tL_premium_boostsStatus, j3, (byte) 1));
                                return;
                            }
                            TLRPC.TL_channels_toggleAutotranslation tL_channels_toggleAutotranslation = new TLRPC.TL_channels_toggleAutotranslation();
                            eb2Var2.getMessagesController();
                            tL_channels_toggleAutotranslation.channel = xi7.i1(eb2Var2.x0);
                            tL_channels_toggleAutotranslation.enabled = z2;
                            eb2Var2.N.setChecked(z2);
                            zArr2[0] = false;
                            deVar2.dismiss();
                            eb2Var2.getConnectionsManager().sendRequest(tL_channels_toggleAutotranslation, new ca1((byte) 2, eb2Var2, z2), 64);
                        }
                    });
                    break;
                }
                break;
            case 3:
                bm3 bm3Var = (bm3) obj2;
                boolean hasUnread = ((yh3) obj).getHasUnread();
                long j3 = this.c;
                if (hasUnread) {
                    bm3Var.y4(j3);
                } else {
                    bm3Var.getMessagesController().s3(j3, null, 0L);
                }
                bm3Var.finishPreviewFragment();
                break;
            case 4:
                az5 az5Var = (az5) obj2;
                Context context = (Context) obj;
                wn6 wn6Var = az5Var.V1;
                if ((az5Var.c2 != null || !wn6Var.i()) && (X = bm.X(context)) != null) {
                    if (az5Var.c2 != null) {
                        ArrayList arrayList = new ArrayList();
                        for (int i = 0; i < wn6Var.m(); i++) {
                            arrayList.add(Long.valueOf(wn6Var.j(i)));
                        }
                        fx3 fx3Var = (fx3) az5Var.c2.b;
                        ArrayList arrayList2 = fx3Var.e;
                        arrayList2.clear();
                        arrayList2.addAll(arrayList);
                        fx3Var.e0();
                        ex3 ex3Var = fx3Var.f;
                        if (ex3Var != null) {
                            ex3Var.a();
                        }
                        az5Var.dismiss();
                        break;
                    } else {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(X);
                        String G = kh6.G(wn6Var.m(), "AddManyMembersAlertTitle", new Object[0]);
                        de deVar2 = alertDialog$Builder.a;
                        deVar2.S = G;
                        StringBuilder sb = new StringBuilder();
                        for (int i2 = 0; i2 < wn6Var.m(); i2++) {
                            TLRPC.User X1 = xi7.s1(az5Var.a).X1(Long.valueOf(wn6Var.j(i2)));
                            if (X1 != null) {
                                if (sb.length() > 0) {
                                    sb.append(", ");
                                }
                                sb.append("**");
                                sb.append(sx2.m(0, X1.first_name, X1.last_name));
                                sb.append("**");
                            }
                        }
                        TLRPC.Chat M0 = xi7.s1(az5Var.a).M0(Long.valueOf(j));
                        if (wn6Var.m() > 5) {
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(bm.V2(kh6.G(wn6Var.m(), "AddManyMembersAlertNamesText", M0.title)));
                            String format = String.format("%d", Integer.valueOf(wn6Var.m()));
                            int indexOf = TextUtils.indexOf(spannableStringBuilder, format);
                            if (indexOf >= 0) {
                                spannableStringBuilder.setSpan(new pgc(bm.o()), indexOf, format.length() + indexOf, 33);
                            }
                            deVar2.U = spannableStringBuilder;
                        } else {
                            deVar2.U = bm.V2(kh6.a0("AddMembersAlertNamesText", null, 2131754392, sb, M0.title));
                        }
                        alertDialog$Builder.j(kh6.M0(2131754479, null), new c35((Object) az5Var, (byte) 15));
                        alertDialog$Builder.g(kh6.M0(2131752563, null), null);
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
                    pVar.f[0].setText(kh6.D0().q(this.c, false, true, true, pVar.D0.invoice.currency));
                } else {
                    pVar.n0 = true;
                    pVar.f[0].setText("");
                    pVar.n0 = false;
                    pVar.I0 = 0L;
                    pVar.R0();
                }
                EditTextBoldCursor editTextBoldCursor = pVar.f[0];
                editTextBoldCursor.setSelection(editTextBoldCursor.length());
                break;
            default:
                h3b h3bVar = (h3b) obj2;
                String str = (String) obj;
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    jh0 jh0Var = new jh0();
                    jh0Var.a = true;
                    jl9 jl9Var = new jl9(h3bVar.O1, str, this.c, h3bVar.H0);
                    jl9Var.e = new wza(h3bVar, b2);
                    Q.showAsSheet(jl9Var, jh0Var);
                    break;
                }
                break;
        }
    }
}
