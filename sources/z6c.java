// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Cells.f;
import org.telegram.ui.ThemeActivity;
import org.telegram.ui.f0;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class z6c extends f {
    public final /* synthetic */ byte v3 = 1;
    public final /* synthetic */ Object w3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z6c(f0 f0Var, Context context, e eVar, int i, ArrayList arrayList, ArrayList arrayList2) {
        super(context, eVar, i, arrayList, arrayList2);
        this.w3 = f0Var;
    }

    @Override // org.telegram.ui.Cells.f
    public final void J1(i6c i6cVar) {
        CharSequence[] charSequenceArr;
        boolean z;
        int[] iArr;
        switch (this.v3) {
            case 0:
                f0 f0Var = ((f0) this.w3).e.a;
                ThemeActivity themeActivity = f0Var.e;
                if (themeActivity.getParentActivity() != null) {
                    if ((i6cVar.J == null || i6cVar.Y) && themeActivity.f != 1) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(themeActivity.getParentActivity());
                        if (i6cVar.b == null) {
                            charSequenceArr = new CharSequence[]{null, on6.M0(2131750817, "ExportTheme")};
                            iArr = new int[]{0, R.drawable.msg_shareout};
                            z = false;
                        } else {
                            TLRPC.TL_theme tL_theme = i6cVar.J;
                            boolean z2 = tL_theme == null || !tL_theme.isDefault;
                            String M0 = on6.M0(2131745057, "ShareFile");
                            String M02 = on6.M0(2131750817, "ExportTheme");
                            TLRPC.TL_theme tL_theme2 = i6cVar.J;
                            String M03 = (tL_theme2 == null || (!tL_theme2.isDefault && tL_theme2.creator)) ? on6.M0(2131751294, "Edit") : null;
                            TLRPC.TL_theme tL_theme3 = i6cVar.J;
                            boolean z3 = z2;
                            charSequenceArr = new CharSequence[]{M0, M02, M03, (tL_theme3 == null || !tL_theme3.creator) ? null : on6.M0(2131743665, "ThemeSetUrl"), z2 ? on6.M0(2131751557, "Delete") : null};
                            z = z3;
                            iArr = new int[]{R.drawable.msg_share, R.drawable.msg_shareout, R.drawable.msg_edit, R.drawable.msg_link, R.drawable.msg_delete};
                        }
                        ji jiVar = new ji((Object) f0Var, (Object) i6cVar, (byte) 14);
                        ee eeVar = alertDialog$Builder.a;
                        eeVar.T = charSequenceArr;
                        eeVar.U = iArr;
                        eeVar.Q = jiVar;
                        themeActivity.showDialog(eeVar);
                        if (z) {
                            eeVar.m(eeVar.O0.size() - 1, j6c.v0(null, j6c.k7, false), j6c.v0(null, j6c.j7, false));
                            break;
                        }
                    }
                }
                break;
        }
    }

    @Override // org.telegram.ui.Cells.f
    public final void K1() {
        byte b = this.v3;
        Object obj = this.w3;
        switch (b) {
            case 0:
                ((f0) obj).e.O0(false);
                break;
            default:
                ((jz0) ((sud) obj).b).z0.run();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z6c(Context context, e eVar, ArrayList arrayList, ArrayList arrayList2, sud sudVar) {
        super(context, eVar, 2, arrayList, arrayList2);
        this.w3 = sudVar;
    }
}
