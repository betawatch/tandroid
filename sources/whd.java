// default package

import android.content.ClipData;
import android.content.ClipboardManager;
import android.text.TextUtils;
import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class whd implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cid b;

    public /* synthetic */ whd(cid cidVar, byte b) {
        this.a = b;
        this.b = cidVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        cid cidVar = this.b;
        switch (b) {
            case 0:
                if (cidVar.y != null) {
                    cn.x1(cidVar.R);
                    cidVar.t0(cidVar.y, null);
                    break;
                }
                break;
            case 1:
                if (cidVar.y != null) {
                    cn.x1(cidVar.R);
                    cidVar.t0(cidVar.y, null);
                    break;
                }
                break;
            case 2:
                ClipboardManager clipboardManager = (ClipboardManager) cidVar.getParentActivity().getSystemService("clipboard");
                if (clipboardManager != null && clipboardManager.hasPrimaryClip()) {
                    ClipData primaryClip = clipboardManager.getPrimaryClip();
                    if (primaryClip != null && primaryClip.getItemCount() != 0) {
                        CharSequence coerceToText = primaryClip.getItemAt(0).coerceToText(cidVar.getParentActivity());
                        if (!TextUtils.isEmpty(coerceToText)) {
                            cidVar.R.setText(coerceToText.toString().trim());
                            n7 n7Var = cidVar.R;
                            n7Var.setSelection(n7Var.length());
                            break;
                        } else {
                            cidVar.W = false;
                            cidVar.x0(true);
                            break;
                        }
                    } else {
                        cidVar.W = false;
                        cidVar.x0(true);
                        break;
                    }
                } else {
                    cidVar.W = false;
                    cidVar.x0(true);
                    break;
                }
                break;
            default:
                cidVar.p0();
                break;
        }
    }
}
