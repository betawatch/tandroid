// default package

import android.text.InputFilter;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class yz9 extends d6 {
    public final /* synthetic */ f0a a;

    public yz9(f0a f0aVar) {
        this.a = f0aVar;
    }

    @Override // d6
    public final void b(int i) {
        final f0a f0aVar = this.a;
        ze2 ze2Var = f0aVar.c;
        f0aVar.j();
        if (i == -1) {
            f0aVar.onBackPressed();
            return;
        }
        final byte b = 1;
        if (i == 1) {
            j0a.d(f0aVar.a);
            return;
        }
        if (i == 9) {
            f0aVar.f();
            return;
        }
        final byte b2 = 0;
        if (i == 10) {
            AlertDialog$Builder c = f0aVar.c();
            de deVar = c.a;
            deVar.S = ki6.M0(bf2.W(f0aVar.d) ? 2131743007 : 2131742874, null);
            TLRPC.Chat chat = f0aVar.d;
            final EditTextBoldCursor d = f0aVar.d(c, chat != null ? chat.title : "");
            d.setFilters(new InputFilter[]{new InputFilter.LengthFilter(40)});
            if (!TextUtils.isEmpty(ze2Var.b.title)) {
                d.setText(ze2Var.b.title);
                d.setSelection(d.length());
            }
            c.j(ki6.M0(2131745586, null), new vd() { // from class: rz9
                @Override // vd
                public final void o(de deVar2, int i2) {
                    byte b3 = b;
                    EditTextBoldCursor editTextBoldCursor = d;
                    f0a f0aVar2 = f0aVar;
                    switch (b3) {
                        case 0:
                            bm.w1(editTextBoldCursor);
                            f0aVar2.c.C(2, editTextBoldCursor.getText().toString());
                            f0aVar2.J.j(100, 0L, null);
                            if (VoIPService.getSharedInstance() != null) {
                                VoIPService.getSharedInstance().playStartRecordSound();
                                break;
                            }
                            break;
                        default:
                            bm.w1(editTextBoldCursor);
                            f0aVar2.c.z(editTextBoldCursor.getText().toString());
                            break;
                    }
                }
            });
            c.g(ki6.M0(2131752564, null), new di4(d, (byte) 4));
            deVar.setOnShowListener(new fi4(d, (byte) 2));
            d.setOnEditorActionListener(new tz9(deVar, b2));
            f0a.o(deVar);
            return;
        }
        if (i != 11) {
            if (i == 12) {
                AlertDialog$Builder c2 = f0aVar.c();
                de deVar2 = c2.a;
                boolean W = bf2.W(f0aVar.d);
                deVar2.S = ki6.M0(W ? 2131743036 : 2131742935, null);
                deVar2.U = ki6.M0(W ? 2131743037 : 2131742936, null);
                c2.j(ki6.M0(2131742937, null), new sz9(f0aVar));
                c2.g(ki6.M0(2131752564, null), null);
                f0a.o(deVar2);
                View d2 = deVar2.d(-1);
                if (d2 instanceof TextView) {
                    ((TextView) d2).setTextColor(gyb.v0(null, gyb.eh, false));
                    return;
                }
                return;
            }
            return;
        }
        AlertDialog$Builder c3 = f0aVar.c();
        de deVar3 = c3.a;
        if (ze2Var.w) {
            boolean z = ze2Var.b.record_video_active;
            deVar3.S = ki6.M0(2131742875, null);
            deVar3.U = ki6.M0(bf2.W(f0aVar.d) ? 2131743008 : 2131742876, null);
            c3.j(ki6.M0(2131744401, null), new c61((byte) 13, f0aVar, z));
            c3.g(ki6.M0(2131752564, null), null);
            f0a.o(deVar3);
            return;
        }
        deVar3.S = ki6.M0(2131742880, null);
        deVar3.U = ki6.M0(2131742882, null);
        final EditTextBoldCursor d3 = f0aVar.d(c3, ki6.M0(2131742897, null));
        c3.j(ki6.M0(2131744475, null), new vd() { // from class: rz9
            @Override // vd
            public final void o(de deVar22, int i2) {
                byte b3 = b2;
                EditTextBoldCursor editTextBoldCursor = d3;
                f0a f0aVar2 = f0aVar;
                switch (b3) {
                    case 0:
                        bm.w1(editTextBoldCursor);
                        f0aVar2.c.C(2, editTextBoldCursor.getText().toString());
                        f0aVar2.J.j(100, 0L, null);
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().playStartRecordSound();
                            break;
                        }
                        break;
                    default:
                        bm.w1(editTextBoldCursor);
                        f0aVar2.c.z(editTextBoldCursor.getText().toString());
                        break;
                }
            }
        });
        c3.g(ki6.M0(2131752564, null), new di4(d3, (byte) 3));
        deVar3.setOnShowListener(new fi4(d3, (byte) 2));
        d3.setOnEditorActionListener(new tz9(deVar3, b2));
        f0a.o(deVar3);
    }
}
