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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ywb extends f {
    public final /* synthetic */ byte s3 = 1;
    public final /* synthetic */ Object t3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ywb(f0 f0Var, Context context, e eVar, int i, ArrayList arrayList, ArrayList arrayList2) {
        super(context, eVar, i, arrayList, arrayList2);
        this.t3 = f0Var;
    }

    @Override // org.telegram.ui.Cells.f
    public final void J1(iwb iwbVar) {
        CharSequence[] charSequenceArr;
        boolean z;
        int[] iArr;
        switch (this.s3) {
            case 0:
                f0 f0Var = ((f0) this.t3).e.a;
                ThemeActivity themeActivity = f0Var.e;
                if (themeActivity.getParentActivity() != null) {
                    if ((iwbVar.G == null || iwbVar.V) && themeActivity.f != 1) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(themeActivity.getParentActivity());
                        if (iwbVar.b == null) {
                            charSequenceArr = new CharSequence[]{null, jh6.M0(2131750817, "ExportTheme")};
                            iArr = new int[]{0, R.drawable.msg_shareout};
                            z = false;
                        } else {
                            TLRPC.TL_theme tL_theme = iwbVar.G;
                            boolean z2 = tL_theme == null || !tL_theme.isDefault;
                            String M0 = jh6.M0(2131745109, "ShareFile");
                            String M02 = jh6.M0(2131750817, "ExportTheme");
                            TLRPC.TL_theme tL_theme2 = iwbVar.G;
                            String M03 = (tL_theme2 == null || (!tL_theme2.isDefault && tL_theme2.creator)) ? jh6.M0(2131751294, "Edit") : null;
                            TLRPC.TL_theme tL_theme3 = iwbVar.G;
                            boolean z3 = z2;
                            charSequenceArr = new CharSequence[]{M0, M02, M03, (tL_theme3 == null || !tL_theme3.creator) ? null : jh6.M0(2131743717, "ThemeSetUrl"), z2 ? jh6.M0(2131751557, "Delete") : null};
                            z = z3;
                            iArr = new int[]{R.drawable.msg_share, R.drawable.msg_shareout, R.drawable.msg_edit, R.drawable.msg_link, R.drawable.msg_delete};
                        }
                        hi hiVar = new hi((Object) f0Var, (Object) iwbVar, (byte) 14);
                        ce ceVar = alertDialog$Builder.a;
                        ceVar.Q = charSequenceArr;
                        ceVar.R = iArr;
                        ceVar.N = hiVar;
                        themeActivity.showDialog(ceVar);
                        if (z) {
                            ceVar.m(ceVar.L0.size() - 1, jwb.x0(null, jwb.q7, false), jwb.x0(null, jwb.p7, false));
                            break;
                        }
                    }
                }
                break;
        }
    }

    @Override // org.telegram.ui.Cells.f
    public final void K1() {
        byte b = this.s3;
        Object obj = this.t3;
        switch (b) {
            case 0:
                ((f0) obj).e.G0(false);
                break;
            default:
                ((vy0) ((xhd) obj).a).w0.run();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ywb(Context context, e eVar, ArrayList arrayList, ArrayList arrayList2, xhd xhdVar) {
        super(context, eVar, 2, arrayList, arrayList2);
        this.t3 = xhdVar;
    }
}
