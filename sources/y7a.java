// default package

import android.text.InputFilter;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class y7a extends d6 {
    public final /* synthetic */ f8a a;

    public y7a(f8a f8aVar) {
        this.a = f8aVar;
    }

    @Override // d6
    public final void b(int i) {
        final f8a f8aVar = this.a;
        dh2 dh2Var = f8aVar.c;
        f8aVar.j();
        if (i == -1) {
            f8aVar.onBackPressed();
            return;
        }
        final byte b = 1;
        if (i == 1) {
            j8a.f(f8aVar.a);
            return;
        }
        if (i == 9) {
            f8aVar.f();
            return;
        }
        final byte b2 = 0;
        if (i == 10) {
            AlertDialog$Builder c = f8aVar.c();
            ef efVar = c.a;
            efVar.V = uo6.M0(fh2.W(f8aVar.d) ? 2131742898 : 2131742765, null);
            TLRPC.Chat chat = f8aVar.d;
            final EditTextBoldCursor d = f8aVar.d(c, chat != null ? chat.title : "");
            d.setFilters(new InputFilter[]{new InputFilter.LengthFilter(40)});
            if (!TextUtils.isEmpty(dh2Var.b.title)) {
                d.setText(dh2Var.b.title);
                d.setSelection(d.length());
            }
            c.j(uo6.M0(2131745508, null), new we() { // from class: r7a
                @Override // we
                public final void y(ef efVar2, int i2) {
                    byte b3 = b;
                    EditTextBoldCursor editTextBoldCursor = d;
                    f8a f8aVar2 = f8aVar;
                    switch (b3) {
                        case 0:
                            cn.x1(editTextBoldCursor);
                            f8aVar2.c.C(2, editTextBoldCursor.getText().toString());
                            f8aVar2.M.j(100, 0L, null);
                            if (VoIPService.getSharedInstance() != null) {
                                VoIPService.getSharedInstance().playStartRecordSound();
                                break;
                            }
                            break;
                        default:
                            cn.x1(editTextBoldCursor);
                            f8aVar2.c.z(editTextBoldCursor.getText().toString());
                            break;
                    }
                }
            });
            c.g(uo6.M0(2131752532, null), new um4(d, (byte) 4));
            efVar.setOnShowListener(new wm4(d, (byte) 2));
            d.setOnEditorActionListener(new t7a(efVar, b2));
            f8a.o(efVar);
            return;
        }
        if (i != 11) {
            if (i == 12) {
                AlertDialog$Builder c2 = f8aVar.c();
                ef efVar2 = c2.a;
                boolean W = fh2.W(f8aVar.d);
                efVar2.V = uo6.M0(W ? 2131742927 : 2131742826, null);
                efVar2.X = uo6.M0(W ? 2131742928 : 2131742827, null);
                c2.j(uo6.M0(2131742828, null), new s7a(f8aVar));
                c2.g(uo6.M0(2131752532, null), null);
                f8a.o(efVar2);
                View d2 = efVar2.d(-1);
                if (d2 instanceof TextView) {
                    ((TextView) d2).setTextColor(d7c.v0(null, d7c.eh, false));
                    return;
                }
                return;
            }
            return;
        }
        AlertDialog$Builder c3 = f8aVar.c();
        ef efVar3 = c3.a;
        if (dh2Var.w) {
            boolean z = dh2Var.b.record_video_active;
            efVar3.V = uo6.M0(2131742766, null);
            efVar3.X = uo6.M0(fh2.W(f8aVar.d) ? 2131742899 : 2131742767, null);
            c3.j(uo6.M0(2131744294, null), new r71((byte) 13, f8aVar, z));
            c3.g(uo6.M0(2131752532, null), null);
            f8a.o(efVar3);
            return;
        }
        efVar3.V = uo6.M0(2131742771, null);
        efVar3.X = uo6.M0(2131742773, null);
        final EditTextBoldCursor d3 = f8aVar.d(c3, uo6.M0(2131742788, null));
        c3.j(uo6.M0(2131744368, null), new we() { // from class: r7a
            @Override // we
            public final void y(ef efVar22, int i2) {
                byte b3 = b2;
                EditTextBoldCursor editTextBoldCursor = d3;
                f8a f8aVar2 = f8aVar;
                switch (b3) {
                    case 0:
                        cn.x1(editTextBoldCursor);
                        f8aVar2.c.C(2, editTextBoldCursor.getText().toString());
                        f8aVar2.M.j(100, 0L, null);
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().playStartRecordSound();
                            break;
                        }
                        break;
                    default:
                        cn.x1(editTextBoldCursor);
                        f8aVar2.c.z(editTextBoldCursor.getText().toString());
                        break;
                }
            }
        });
        c3.g(uo6.M0(2131752532, null), new um4(d3, (byte) 3));
        efVar3.setOnShowListener(new wm4(d3, (byte) 2));
        d3.setOnEditorActionListener(new t7a(efVar3, b2));
        f8a.o(efVar3);
    }
}
