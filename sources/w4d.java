// default package

import android.content.ClipData;
import android.content.ClipboardManager;
import android.text.TextUtils;
import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class w4d implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b5d b;

    public /* synthetic */ w4d(b5d b5dVar, byte b) {
        this.a = b;
        this.b = b5dVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        b5d b5dVar = this.b;
        switch (b) {
            case 0:
                if (b5dVar.y != null) {
                    bm.w1(b5dVar.O);
                    b5dVar.n0(b5dVar.y, null);
                    break;
                }
                break;
            case 1:
                if (b5dVar.y != null) {
                    bm.w1(b5dVar.O);
                    b5dVar.n0(b5dVar.y, null);
                    break;
                }
                break;
            case 2:
                ClipboardManager clipboardManager = (ClipboardManager) b5dVar.getParentActivity().getSystemService("clipboard");
                if (clipboardManager != null && clipboardManager.hasPrimaryClip()) {
                    ClipData primaryClip = clipboardManager.getPrimaryClip();
                    if (primaryClip != null && primaryClip.getItemCount() != 0) {
                        CharSequence coerceToText = primaryClip.getItemAt(0).coerceToText(b5dVar.getParentActivity());
                        if (!TextUtils.isEmpty(coerceToText)) {
                            b5dVar.O.setText(coerceToText.toString().trim());
                            n7 n7Var = b5dVar.O;
                            n7Var.setSelection(n7Var.length());
                            break;
                        } else {
                            b5dVar.T = false;
                            b5dVar.q0(true);
                            break;
                        }
                    } else {
                        b5dVar.T = false;
                        b5dVar.q0(true);
                        break;
                    }
                } else {
                    b5dVar.T = false;
                    b5dVar.q0(true);
                    break;
                }
                break;
            default:
                b5dVar.j0();
                break;
        }
    }
}
