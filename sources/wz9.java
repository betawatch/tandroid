// default package

import android.text.InputFilter;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class wz9 extends d6 {
    public final /* synthetic */ d0a a;

    public wz9(d0a d0aVar) {
        this.a = d0aVar;
    }

    @Override // d6
    public final void b(int i) {
        final d0a d0aVar = this.a;
        ze2 ze2Var = d0aVar.c;
        d0aVar.j();
        if (i == -1) {
            d0aVar.onBackPressed();
            return;
        }
        final byte b = 1;
        if (i == 1) {
            h0a.d(d0aVar.a);
            return;
        }
        if (i == 9) {
            d0aVar.f();
            return;
        }
        final byte b2 = 0;
        if (i == 10) {
            AlertDialog$Builder c = d0aVar.c();
            de deVar = c.a;
            deVar.S = ii6.M0(bf2.W(d0aVar.d) ? 2131743007 : 2131742874, null);
            TLRPC.Chat chat = d0aVar.d;
            final EditTextBoldCursor d = d0aVar.d(c, chat != null ? chat.title : "");
            d.setFilters(new InputFilter[]{new InputFilter.LengthFilter(40)});
            if (!TextUtils.isEmpty(ze2Var.b.title)) {
                d.setText(ze2Var.b.title);
                d.setSelection(d.length());
            }
            c.j(ii6.M0(2131745586, null), new vd() { // from class: pz9
                @Override // vd
                public final void o(de deVar2, int i2) {
                    byte b3 = b;
                    EditTextBoldCursor editTextBoldCursor = d;
                    d0a d0aVar2 = d0aVar;
                    switch (b3) {
                        case 0:
                            bm.w1(editTextBoldCursor);
                            d0aVar2.c.C(2, editTextBoldCursor.getText().toString());
                            d0aVar2.J.j(100, 0L, null);
                            if (VoIPService.getSharedInstance() != null) {
                                VoIPService.getSharedInstance().playStartRecordSound();
                                break;
                            }
                            break;
                        default:
                            bm.w1(editTextBoldCursor);
                            d0aVar2.c.z(editTextBoldCursor.getText().toString());
                            break;
                    }
                }
            });
            c.g(ii6.M0(2131752564, null), new di4(d, (byte) 4));
            deVar.setOnShowListener(new fi4(d, (byte) 2));
            d.setOnEditorActionListener(new rz9(deVar, b2));
            d0a.o(deVar);
            return;
        }
        if (i != 11) {
            if (i == 12) {
                AlertDialog$Builder c2 = d0aVar.c();
                de deVar2 = c2.a;
                boolean W = bf2.W(d0aVar.d);
                deVar2.S = ii6.M0(W ? 2131743036 : 2131742935, null);
                deVar2.U = ii6.M0(W ? 2131743037 : 2131742936, null);
                c2.j(ii6.M0(2131742937, null), new qz9(d0aVar));
                c2.g(ii6.M0(2131752564, null), null);
                d0a.o(deVar2);
                View d2 = deVar2.d(-1);
                if (d2 instanceof TextView) {
                    ((TextView) d2).setTextColor(eyb.v0(null, eyb.eh, false));
                    return;
                }
                return;
            }
            return;
        }
        AlertDialog$Builder c3 = d0aVar.c();
        de deVar3 = c3.a;
        if (ze2Var.w) {
            boolean z = ze2Var.b.record_video_active;
            deVar3.S = ii6.M0(2131742875, null);
            deVar3.U = ii6.M0(bf2.W(d0aVar.d) ? 2131743008 : 2131742876, null);
            c3.j(ii6.M0(2131744401, null), new c61((byte) 13, d0aVar, z));
            c3.g(ii6.M0(2131752564, null), null);
            d0a.o(deVar3);
            return;
        }
        deVar3.S = ii6.M0(2131742880, null);
        deVar3.U = ii6.M0(2131742882, null);
        final EditTextBoldCursor d3 = d0aVar.d(c3, ii6.M0(2131742897, null));
        c3.j(ii6.M0(2131744475, null), new vd() { // from class: pz9
            @Override // vd
            public final void o(de deVar22, int i2) {
                byte b3 = b2;
                EditTextBoldCursor editTextBoldCursor = d3;
                d0a d0aVar2 = d0aVar;
                switch (b3) {
                    case 0:
                        bm.w1(editTextBoldCursor);
                        d0aVar2.c.C(2, editTextBoldCursor.getText().toString());
                        d0aVar2.J.j(100, 0L, null);
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().playStartRecordSound();
                            break;
                        }
                        break;
                    default:
                        bm.w1(editTextBoldCursor);
                        d0aVar2.c.z(editTextBoldCursor.getText().toString());
                        break;
                }
            }
        });
        c3.g(ii6.M0(2131752564, null), new di4(d3, (byte) 3));
        deVar3.setOnShowListener(new fi4(d3, (byte) 2));
        d3.setOnEditorActionListener(new rz9(deVar3, b2));
        d0a.o(deVar3);
    }
}
