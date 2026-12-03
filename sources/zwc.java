// default package

import android.content.ClipboardManager;
import java.util.ArrayList;
import org.telegram.utils.twidget.z;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zwc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ zwc(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        CharSequence text;
        byte b = this.a;
        int i = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                axc axcVar = (axc) obj;
                ol.d3(new ihc(axcVar, i, axc.k(axcVar.R, i), (byte) 3));
                break;
            case 1:
                eyc eycVar = (eyc) obj;
                if (eycVar.r && !eycVar.y && i == eycVar.l0) {
                    eycVar.postDelayed(eycVar.m0, 500L);
                    break;
                }
                break;
            case 2:
                gzc gzcVar = (gzc) obj;
                ArrayList arrayList = gzcVar.w;
                try {
                    ClipboardManager clipboardManager = (ClipboardManager) gzcVar.getParentActivity().getSystemService("clipboard");
                    if (clipboardManager != null && clipboardManager.getPrimaryClip() != null && clipboardManager.getPrimaryClip().getItemCount() != 0 && (text = clipboardManager.getPrimaryClip().getItemAt(0).getText()) != null) {
                        String[] split = text.toString().trim().toLowerCase().split("\\s+");
                        for (int i2 = 0; i < arrayList.size() && i2 < split.length; i2++) {
                            ((k1d) arrayList.get(i)).setText(split[i2]);
                            i++;
                        }
                        gzcVar.d0();
                        break;
                    }
                } catch (Exception unused) {
                    return;
                }
                break;
            case 3:
                r0d r0dVar = (r0d) obj;
                if (!r0dVar.r && i == r0dVar.K) {
                    r0dVar.M = false;
                    r0dVar.a.g3.O(true);
                    break;
                }
                break;
            case 4:
                y4d y4dVar = (y4d) obj;
                llc llcVar = y4dVar.a;
                if (i == -1) {
                    if (llcVar.c0()) {
                        llcVar.f0();
                        y4dVar.n();
                    }
                    y4dVar.K = false;
                    break;
                } else if (i == 1) {
                    if (y4dVar.L) {
                        y4dVar.L = false;
                        llcVar.g0();
                        break;
                    }
                } else if (i != -3 && i == -2 && llcVar.c0()) {
                    y4dVar.L = true;
                    llcVar.f0();
                    y4dVar.n();
                    break;
                }
                break;
            default:
                try {
                    ((z) obj).h(i);
                    break;
                } catch (Exception unused2) {
                    return;
                }
        }
    }
}
