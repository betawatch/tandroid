// default package

import android.text.InputFilter;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class y8a extends d6 {
    public final /* synthetic */ f9a a;

    public y8a(f9a f9aVar) {
        this.a = f9aVar;
    }

    @Override // d6
    public final void b(int i) {
        final f9a f9aVar = this.a;
        fh2 fh2Var = f9aVar.c;
        f9aVar.j();
        if (i == -1) {
            f9aVar.onBackPressed();
            return;
        }
        final byte b = 1;
        if (i == 1) {
            j9a.f(f9aVar.a);
            return;
        }
        if (i == 9) {
            f9aVar.f();
            return;
        }
        final byte b2 = 0;
        if (i == 10) {
            AlertDialog$Builder c = f9aVar.c();
            ef efVar = c.a;
            efVar.V = xo6.M0(hh2.W(f9aVar.d) ? 2131742895 : 2131742762, null);
            TLRPC.Chat chat = f9aVar.d;
            final EditTextBoldCursor d = f9aVar.d(c, chat != null ? chat.title : "");
            d.setFilters(new InputFilter[]{new InputFilter.LengthFilter(40)});
            if (!TextUtils.isEmpty(fh2Var.b.title)) {
                d.setText(fh2Var.b.title);
                d.setSelection(d.length());
            }
            c.j(xo6.M0(2131745505, null), new we() { // from class: r8a
                @Override // we
                public final void y(ef efVar2, int i2) {
                    byte b3 = b;
                    EditTextBoldCursor editTextBoldCursor = d;
                    f9a f9aVar2 = f9aVar;
                    switch (b3) {
                        case 0:
                            cn.x1(editTextBoldCursor);
                            f9aVar2.c.C(2, editTextBoldCursor.getText().toString());
                            f9aVar2.M.j(100, 0L, null);
                            if (VoIPService.getSharedInstance() != null) {
                                VoIPService.getSharedInstance().playStartRecordSound();
                                break;
                            }
                            break;
                        default:
                            cn.x1(editTextBoldCursor);
                            f9aVar2.c.z(editTextBoldCursor.getText().toString());
                            break;
                    }
                }
            });
            c.g(xo6.M0(2131752532, null), new wm4(d, (byte) 4));
            efVar.setOnShowListener(new ym4(d, (byte) 2));
            d.setOnEditorActionListener(new t8a(efVar, b2));
            f9a.o(efVar);
            return;
        }
        if (i != 11) {
            if (i == 12) {
                AlertDialog$Builder c2 = f9aVar.c();
                ef efVar2 = c2.a;
                boolean W = hh2.W(f9aVar.d);
                efVar2.V = xo6.M0(W ? 2131742924 : 2131742823, null);
                efVar2.X = xo6.M0(W ? 2131742925 : 2131742824, null);
                c2.j(xo6.M0(2131742825, null), new s8a(f9aVar));
                c2.g(xo6.M0(2131752532, null), null);
                f9a.o(efVar2);
                View d2 = efVar2.d(-1);
                if (d2 instanceof TextView) {
                    ((TextView) d2).setTextColor(l8c.v0(null, l8c.eh, false));
                    return;
                }
                return;
            }
            return;
        }
        AlertDialog$Builder c3 = f9aVar.c();
        ef efVar3 = c3.a;
        if (fh2Var.w) {
            boolean z = fh2Var.b.record_video_active;
            efVar3.V = xo6.M0(2131742763, null);
            efVar3.X = xo6.M0(hh2.W(f9aVar.d) ? 2131742896 : 2131742764, null);
            c3.j(xo6.M0(2131744291, null), new t71((byte) 13, f9aVar, z));
            c3.g(xo6.M0(2131752532, null), null);
            f9a.o(efVar3);
            return;
        }
        efVar3.V = xo6.M0(2131742768, null);
        efVar3.X = xo6.M0(2131742770, null);
        final EditTextBoldCursor d3 = f9aVar.d(c3, xo6.M0(2131742785, null));
        c3.j(xo6.M0(2131744365, null), new we() { // from class: r8a
            @Override // we
            public final void y(ef efVar22, int i2) {
                byte b3 = b2;
                EditTextBoldCursor editTextBoldCursor = d3;
                f9a f9aVar2 = f9aVar;
                switch (b3) {
                    case 0:
                        cn.x1(editTextBoldCursor);
                        f9aVar2.c.C(2, editTextBoldCursor.getText().toString());
                        f9aVar2.M.j(100, 0L, null);
                        if (VoIPService.getSharedInstance() != null) {
                            VoIPService.getSharedInstance().playStartRecordSound();
                            break;
                        }
                        break;
                    default:
                        cn.x1(editTextBoldCursor);
                        f9aVar2.c.z(editTextBoldCursor.getText().toString());
                        break;
                }
            }
        });
        c3.g(xo6.M0(2131752532, null), new wm4(d3, (byte) 3));
        efVar3.setOnShowListener(new ym4(d3, (byte) 2));
        d3.setOnEditorActionListener(new t8a(efVar3, b2));
        f9a.o(efVar3);
    }
}
