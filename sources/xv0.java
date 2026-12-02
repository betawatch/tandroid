// default package

import android.net.Uri;
import android.webkit.DownloadListener;
import android.webkit.URLUtil;
import android.widget.TextView;
import java.util.List;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final class xv0 implements DownloadListener {
    public final /* synthetic */ yv0 a;

    public xv0(yv0 yv0Var) {
        this.a = yv0Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0046, code lost:
    
        if (android.text.TextUtils.isEmpty(r1.substring(r2 + 1)) != false) goto L9;
     */
    @Override // android.webkit.DownloadListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDownloadStart(String str, String str2, String str3, String str4, long j) {
        String guessFileName;
        StringBuilder m = psb.m("onDownloadStart ", str, " ", str2, " ");
        rw6.v(m, str3, " ", str4, " ");
        m.append(j);
        String sb = m.toString();
        yv0 yv0Var = this.a;
        yv0Var.b(sb);
        try {
            if (str.startsWith("blob:")) {
                return;
            }
            try {
                List<String> pathSegments = Uri.parse(str).getPathSegments();
                guessFileName = pathSegments.get(pathSegments.size() - 1);
                int lastIndexOf = guessFileName.lastIndexOf(".");
                if (lastIndexOf > 0) {
                }
            } catch (Exception unused) {
            }
            guessFileName = URLUtil.guessFileName(str, str3, str4);
            String V = gl.V(guessFileName);
            wd7 wd7Var = new wd7((Object) this, (Object) str, (Object) str4, (Object) str2, (Object) V, (byte) 9);
            if (sr3.q(dgc.t0).c(8, j)) {
                wd7Var.run();
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(yv0Var.getContext());
            hd hdVar = alertDialog$Builder.a;
            hdVar.S = ue6.M0(2131742475, null);
            hdVar.U = gl.T2(j > 0 ? ue6.a0(null, null, 2131742476, V, gl.j0(j, false, false)) : ue6.a0(null, null, 2131742477, V));
            alertDialog$Builder.j(ue6.M0(2131742474, null), new ng0(wd7Var, (byte) 15));
            alertDialog$Builder.g(ue6.M0(2131752562, null), null);
            TextView textView = (TextView) alertDialog$Builder.o().c(-2);
            if (textView != null) {
                cub.X(textView, etb.q7, null);
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }
}
