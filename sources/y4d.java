// default package

import android.content.ClipData;
import android.content.ClipboardManager;
import android.text.TextUtils;
import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class y4d implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d5d b;

    public /* synthetic */ y4d(d5d d5dVar, byte b) {
        this.a = b;
        this.b = d5dVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        d5d d5dVar = this.b;
        switch (b) {
            case 0:
                if (d5dVar.y != null) {
                    bm.w1(d5dVar.O);
                    d5dVar.n0(d5dVar.y, null);
                    break;
                }
                break;
            case 1:
                if (d5dVar.y != null) {
                    bm.w1(d5dVar.O);
                    d5dVar.n0(d5dVar.y, null);
                    break;
                }
                break;
            case 2:
                ClipboardManager clipboardManager = (ClipboardManager) d5dVar.getParentActivity().getSystemService("clipboard");
                if (clipboardManager != null && clipboardManager.hasPrimaryClip()) {
                    ClipData primaryClip = clipboardManager.getPrimaryClip();
                    if (primaryClip != null && primaryClip.getItemCount() != 0) {
                        CharSequence coerceToText = primaryClip.getItemAt(0).coerceToText(d5dVar.getParentActivity());
                        if (!TextUtils.isEmpty(coerceToText)) {
                            d5dVar.O.setText(coerceToText.toString().trim());
                            n7 n7Var = d5dVar.O;
                            n7Var.setSelection(n7Var.length());
                            break;
                        } else {
                            d5dVar.T = false;
                            d5dVar.q0(true);
                            break;
                        }
                    } else {
                        d5dVar.T = false;
                        d5dVar.q0(true);
                        break;
                    }
                } else {
                    d5dVar.T = false;
                    d5dVar.q0(true);
                    break;
                }
                break;
            default:
                d5dVar.j0();
                break;
        }
    }
}
