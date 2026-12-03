// default package

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.ImageView;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class yy1 implements TextWatcher {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ View c;

    public yy1(ChatActivityEnterView chatActivityEnterView) {
        this.a = (byte) 0;
        this.c = chatActivityEnterView;
        this.b = true;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        vy1 vy1Var;
        bw1 bw1Var;
        int j;
        byte b = this.a;
        View view = this.c;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) view;
                if (this.b && !chatActivityEnterView.G3 && chatActivityEnterView.H3 <= 0 && (vy1Var = chatActivityEnterView.F0) != null && vy1Var.hasFocus() && editable != null && !TextUtils.isEmpty(editable.toString().trim()) && (bw1Var = chatActivityEnterView.E3) != null && !bw1Var.y() && !chatActivityEnterView.l6 && chatActivityEnterView.l() != 0 && mc.b(chatActivityEnterView.R, chatActivityEnterView.l()) != null) {
                    ol.e3(new ap1(this, (byte) 15), 250L);
                    break;
                }
                break;
            case 1:
                kj6 kj6Var = (kj6) view;
                ImageView imageView = kj6Var.f;
                if (this.b) {
                    if (imageView.getVisibility() != 0 && !TextUtils.isEmpty(editable)) {
                        if (kj6Var.E) {
                            imageView.callOnClick();
                        }
                        ol.U3(imageView, true, 0.1f, true, true);
                        break;
                    } else if (imageView.getVisibility() != 8 && TextUtils.isEmpty(editable)) {
                        ol.U3(imageView, false, 0.1f, true, true);
                        break;
                    }
                }
                break;
            case 2:
                zy8 zy8Var = (zy8) view;
                if (!this.b && editable.length() > 12) {
                    this.b = true;
                    editable.delete(12, editable.length());
                    ol.A3(zy8Var);
                    try {
                        zy8Var.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    this.b = false;
                    break;
                }
                break;
            default:
                qrb qrbVar = (qrb) view;
                orb orbVar = qrbVar.s0;
                if (this.b && qrbVar.y0 > 0 && qrbVar.z0 > 0 && !qrbVar.B0 && orbVar.getLayout() != null) {
                    int height = orbVar.getLayout().getHeight();
                    float f = ol.q.y / 3.0f;
                    float f2 = height;
                    if (f2 > f && (j = Utilities.j((int) ((f / f2) * qrbVar.getBaseFontSize()), qrbVar.z0, qrbVar.y0)) != qrbVar.getBaseFontSize()) {
                        qrbVar.setBaseFontSize(j);
                        Runnable runnable = qrbVar.A0;
                        if (runnable != null) {
                            runnable.run();
                        }
                    }
                }
                qrbVar.t();
                break;
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        switch (this.a) {
            case 0:
                this.b = charSequence == null || TextUtils.isEmpty(charSequence.toString().trim());
                break;
            case 1:
            case 2:
                break;
            default:
                this.b = i3 > 3;
                break;
        }
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        byte b = this.a;
    }

    public yy1(kj6 kj6Var, boolean z) {
        this.a = (byte) 1;
        this.c = kj6Var;
        this.b = z;
    }

    public /* synthetic */ yy1(View view, byte b) {
        this.a = b;
        this.c = view;
    }

    private final void a(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void b(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void c(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void d(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void e(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void f(int i, int i2, int i3, CharSequence charSequence) {
    }
}
