// default package

import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import java.io.File;
import org.telegram.messenger.ApplicationLoaderImpl;
import org.telegram.messenger.a;
import org.telegram.ui.web.HttpGetFileTask;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vid implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ vid(Object obj, int i, byte b) {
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
                wid widVar = (wid) obj;
                EditText editText = widVar.a;
                TextView[] textViewArr = widVar.R;
                TextView textView = textViewArr[i];
                if (textView != null && !TextUtils.isEmpty(textView.getText())) {
                    String charSequence = textViewArr[i].getText().toString();
                    editText.setText(charSequence);
                    editText.setSelection(charSequence.length());
                    widVar.a();
                    widVar.a();
                    Runnable runnable = widVar.r;
                    if (runnable != null) {
                        editText.post(runnable);
                        break;
                    }
                }
                break;
            default:
                uvc uvcVar = (uvc) obj;
                int i2 = uvcVar.b.i.q;
                if (i2 != 2) {
                    if (i2 != 3) {
                        File g = a.a.g();
                        if (g != null) {
                            cn.w2(g, "Telegram.apk", "application/vnd.android.package-archive", uvcVar.d, null, false);
                            break;
                        }
                    } else {
                        ((ApplicationLoaderImpl) a.a).getClass();
                        kk0 e = kk0.e();
                        if (e.j) {
                            HttpGetFileTask httpGetFileTask = e.l;
                            if (httpGetFileTask != null) {
                                httpGetFileTask.cancel(false);
                            }
                            e.j = false;
                            j38.e().k(j38.Z4, new Object[0]);
                        }
                        uvcVar.updateAppUpdateViews(i, true);
                        break;
                    }
                } else {
                    ((ApplicationLoaderImpl) a.a).getClass();
                    kk0.e().b(false);
                    uvcVar.updateAppUpdateViews(i, true);
                    break;
                }
                break;
        }
    }
}
