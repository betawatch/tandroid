// default package

import android.text.InputFilter;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class vz9 extends d6 {
    public final /* synthetic */ c0a a;

    public vz9(c0a c0aVar) {
        this.a = c0aVar;
    }

    @Override // d6
    public final void b(int i) {
        final c0a c0aVar = this.a;
        ze2 ze2Var = c0aVar.c;
        c0aVar.j();
        if (i == -1) {
            c0aVar.onBackPressed();
            return;
        }
        final byte b = 1;
        if (i == 1) {
            g0a.d(c0aVar.a);
            return;
        }
        if (i == 9) {
            c0aVar.f();
            return;
        }
        final byte b2 = 0;
        if (i == 10) {
            AlertDialog$Builder c = c0aVar.c();
            de deVar = c.a;
            deVar.S = hi6.M0(bf2.W(c0aVar.d) ? 2131743007 : 2131742874, null);
            TLRPC.Chat chat = c0aVar.d;
            final EditTextBoldCursor d = c0aVar.d(c, chat != null ? chat.title : "");
            d.setFilters(new InputFilter[]{new InputFilter.LengthFilter(40)});
            if (!TextUtils.isEmpty(ze2Var.b.title)) {
                d.setText(ze2Var.b.title);
                d.setSelection(d.length());
            }
            c.j(hi6.M0(2131745586, null), new vd() { // from class: oz9
                @Override // vd
                public final void o(de deVar2, int i2) {
                    byte b3 = b;
                    EditTextBoldCursor editTextBoldCursor = d;
                    c0a c0aVar2 = c0aVar;
                    switch (b3) {
                        case 0:
                            bm.w1(editTextBoldCursor);
                            c0aVar2.c.C(2, editTextBoldCursor.getText().toString());
                            c0aVar2.J.j(100, 0L, null);
                            if (VoIPService.getSharedInstance() != null) {
                                VoIPService.getSharedInstance().playStartRecordSound();
                                break;
                            }
                            break;
                        default:
                            bm.w1(editTextBoldCursor);
                            c0aVar2.c.z(editTextBoldCursor.getText().toString());
                            break;
                    }
                }
            });
            c.g(hi6.M0(2131752564, null), new ci4(d, (byte) 4));
            deVar.setOnShowListener(new ei4(d, (byte) 2));
            d.setOnEditorActionListener(new qz9(deVar, b2));
            c0a.o(deVar);
            return;
        }
        if (i != 11) {
            if (i == 12) {
                AlertDialog$Builder c2 = c0aVar.c();
                de deVar2 = c2.a;
                boolean W = bf2.W(c0aVar.d);
                deVar2.S = hi6.M0(W ? 2131743036 : 2131742935, null);
                deVar2.U = hi6.M0(W ? 2131743037 : 2131742936, null);
                c2.j(hi6.M0(2131742937, null), new pz9(c0aVar));
                c2.g(hi6.M0(2131752564, null), null);
                c0a.o(deVar2);
                View d2 = deVar2.d(-1);
                if (d2 instanceof TextView) {
                    ((TextView) d2).setTextColor(cyb.v0(null, cyb.eh, false));
                    return;
                }
                return;
            }
            return;
        }
        AlertDialog$Builder c3 = c0aVar.c();
        de deVar3 = c3.a;
        if (ze2Var.w) {
            boolean z = ze2Var.b.record_video_active;
            deVar3.S = hi6.M0(2131742875, null);
            deVar3.U = hi6.M0(bf2.W(c0aVar.d) ? 2131743008 : 2131742876, null);
            c3.j(hi6.M0(2131744401, null), new c61((byte) 13, c0aVar, z));
            c3.g(hi6.M0(2131752564, null), null);
            c0a.o(deVar3);
            return;
        }
        deVar3.S = hi6.M0(2131742880, null);
        deVar3.U = hi6.M0(2131742882, null);
        final EditTextBoldCursor d3 = c0aVar.d(c3, hi6.M0(2131742897, null));
        c3.j(hi6.M0(2131744475, null), new vd() { // from class: oz9
            @Override // vd
            public final void o(de deVar22, int i2) {
                byte b3 = b2;
                EditTextBoldCursor editTextBoldCursor = d3;
                c0a c0aVar2 = c0aVar;
                switch (b3) {
                    case 0:
                        bm.w1(editTextBoldCursor);
                        c0aVar2.c.C(2, editTextBoldCursor.getText().toString());
                        c0aVar2.J.j(100, 0L, null);
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().playStartRecordSound();
                            break;
                        }
                        break;
                    default:
                        bm.w1(editTextBoldCursor);
                        c0aVar2.c.z(editTextBoldCursor.getText().toString());
                        break;
                }
            }
        });
        c3.g(hi6.M0(2131752564, null), new ci4(d3, (byte) 3));
        deVar3.setOnShowListener(new ei4(d3, (byte) 2));
        d3.setOnEditorActionListener(new qz9(deVar3, b2));
        c0a.o(deVar3);
    }
}
