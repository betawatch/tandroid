// default package

import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import java.io.File;
import org.telegram.messenger.ApplicationLoaderImpl;
import org.telegram.messenger.a;
import org.telegram.ui.web.HttpGetFileTask;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v5d implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ v5d(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        int i = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                w5d w5dVar = (w5d) obj;
                EditText editText = w5dVar.a;
                TextView[] textViewArr = w5dVar.O;
                TextView textView = textViewArr[i];
                if (textView != null && !TextUtils.isEmpty(textView.getText())) {
                    String charSequence = textViewArr[i].getText().toString();
                    editText.setText(charSequence);
                    editText.setSelection(charSequence.length());
                    w5dVar.a();
                    w5dVar.a();
                    Runnable runnable = w5dVar.r;
                    if (runnable != null) {
                        editText.post(runnable);
                        break;
                    }
                }
                break;
            default:
                qkc qkcVar = (qkc) obj;
                int i2 = qkcVar.b.i.q;
                if (i2 != 2) {
                    if (i2 != 3) {
                        File g = a.a.g();
                        if (g != null) {
                            bm.v2(g, "Telegram.apk", "application/vnd.android.package-archive", qkcVar.d, null, false);
                            break;
                        }
                    } else {
                        ((ApplicationLoaderImpl) a.a).getClass();
                        yi0 e = yi0.e();
                        if (e.j) {
                            HttpGetFileTask httpGetFileTask = e.l;
                            if (httpGetFileTask != null) {
                                httpGetFileTask.cancel(false);
                            }
                            e.j = false;
                            rv7.e().k(rv7.V4, new Object[0]);
                        }
                        qkcVar.updateAppUpdateViews(i, true);
                        break;
                    }
                } else {
                    ((ApplicationLoaderImpl) a.a).getClass();
                    yi0.e().b(false);
                    qkcVar.updateAppUpdateViews(i, true);
                    break;
                }
                break;
        }
    }
}
