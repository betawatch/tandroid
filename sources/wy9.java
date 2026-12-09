// default package

import android.text.InputFilter;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class wy9 extends d6 {
    public final /* synthetic */ dz9 a;

    public wy9(dz9 dz9Var) {
        this.a = dz9Var;
    }

    @Override // d6
    public final void b(int i) {
        final dz9 dz9Var = this.a;
        ue2 ue2Var = dz9Var.c;
        dz9Var.j();
        if (i == -1) {
            dz9Var.onBackPressed();
            return;
        }
        final byte b = 1;
        if (i == 1) {
            hz9.e(dz9Var.a);
            return;
        }
        if (i == 9) {
            dz9Var.f();
            return;
        }
        final byte b2 = 0;
        if (i == 10) {
            AlertDialog$Builder c = dz9Var.c();
            de deVar = c.a;
            deVar.S = kh6.M0(we2.W(dz9Var.d) ? 2131743038 : 2131742905, null);
            TLRPC.Chat chat = dz9Var.d;
            final EditTextBoldCursor d = dz9Var.d(c, chat != null ? chat.title : "");
            d.setFilters(new InputFilter[]{new InputFilter.LengthFilter(40)});
            if (!TextUtils.isEmpty(ue2Var.b.title)) {
                d.setText(ue2Var.b.title);
                d.setSelection(d.length());
            }
            c.j(kh6.M0(2131745610, null), new vd() { // from class: py9
                @Override // vd
                public final void m(de deVar2, int i2) {
                    byte b3 = b;
                    EditTextBoldCursor editTextBoldCursor = d;
                    dz9 dz9Var2 = dz9Var;
                    switch (b3) {
                        case 0:
                            bm.w1(editTextBoldCursor);
                            dz9Var2.c.C(2, editTextBoldCursor.getText().toString());
                            dz9Var2.J.j(100, 0L, null);
                            if (VoIPService.getSharedInstance() != null) {
                                VoIPService.getSharedInstance().playStartRecordSound();
                                break;
                            }
                            break;
                        default:
                            bm.w1(editTextBoldCursor);
                            dz9Var2.c.z(editTextBoldCursor.getText().toString());
                            break;
                    }
                }
            });
            c.g(kh6.M0(2131752563, null), new oh4(d, (byte) 4));
            deVar.setOnShowListener(new qh4(d, (byte) 2));
            d.setOnEditorActionListener(new ry9(deVar, b2));
            dz9.o(deVar);
            return;
        }
        if (i != 11) {
            if (i == 12) {
                AlertDialog$Builder c2 = dz9Var.c();
                de deVar2 = c2.a;
                boolean W = we2.W(dz9Var.d);
                deVar2.S = kh6.M0(W ? 2131743067 : 2131742966, null);
                deVar2.U = kh6.M0(W ? 2131743068 : 2131742967, null);
                c2.j(kh6.M0(2131742968, null), new qy9(dz9Var));
                c2.g(kh6.M0(2131752563, null), null);
                dz9.o(deVar2);
                View d2 = deVar2.d(-1);
                if (d2 instanceof TextView) {
                    ((TextView) d2).setTextColor(nwb.x0(null, nwb.kh, false));
                    return;
                }
                return;
            }
            return;
        }
        AlertDialog$Builder c3 = dz9Var.c();
        de deVar3 = c3.a;
        if (ue2Var.w) {
            boolean z = ue2Var.b.record_video_active;
            deVar3.S = kh6.M0(2131742906, null);
            deVar3.U = kh6.M0(we2.W(dz9Var.d) ? 2131743039 : 2131742907, null);
            c3.j(kh6.M0(2131744431, null), new c61((byte) 13, dz9Var, z));
            c3.g(kh6.M0(2131752563, null), null);
            dz9.o(deVar3);
            return;
        }
        deVar3.S = kh6.M0(2131742911, null);
        deVar3.U = kh6.M0(2131742913, null);
        final EditTextBoldCursor d3 = dz9Var.d(c3, kh6.M0(2131742928, null));
        c3.j(kh6.M0(2131744505, null), new vd() { // from class: py9
            @Override // vd
            public final void m(de deVar22, int i2) {
                byte b3 = b2;
                EditTextBoldCursor editTextBoldCursor = d3;
                dz9 dz9Var2 = dz9Var;
                switch (b3) {
                    case 0:
                        bm.w1(editTextBoldCursor);
                        dz9Var2.c.C(2, editTextBoldCursor.getText().toString());
                        dz9Var2.J.j(100, 0L, null);
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().playStartRecordSound();
                            break;
                        }
                        break;
                    default:
                        bm.w1(editTextBoldCursor);
                        dz9Var2.c.z(editTextBoldCursor.getText().toString());
                        break;
                }
            }
        });
        c3.g(kh6.M0(2131752563, null), new oh4(d3, (byte) 3));
        deVar3.setOnShowListener(new qh4(d3, (byte) 2));
        d3.setOnEditorActionListener(new ry9(deVar3, b2));
        dz9.o(deVar3);
    }
}
