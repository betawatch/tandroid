// default package

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.ImageView;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class zy1 implements TextWatcher {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ View c;

    public zy1(ChatActivityEnterView chatActivityEnterView) {
        this.a = (byte) 0;
        this.c = chatActivityEnterView;
        this.b = true;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        wy1 wy1Var;
        cw1 cw1Var;
        int j;
        byte b = this.a;
        View view = this.c;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) view;
                if (this.b && !chatActivityEnterView.G3 && chatActivityEnterView.H3 <= 0 && (wy1Var = chatActivityEnterView.F0) != null && wy1Var.hasFocus() && editable != null && !TextUtils.isEmpty(editable.toString().trim()) && (cw1Var = chatActivityEnterView.E3) != null && !cw1Var.y() && !chatActivityEnterView.l6 && chatActivityEnterView.l() != 0 && nc.b(chatActivityEnterView.R, chatActivityEnterView.l()) != null) {
                    pl.f3(new cp1(this, (byte) 15), 250L);
                    break;
                }
                break;
            case 1:
                lj6 lj6Var = (lj6) view;
                ImageView imageView = lj6Var.f;
                if (this.b) {
                    if (imageView.getVisibility() != 0 && !TextUtils.isEmpty(editable)) {
                        if (lj6Var.E) {
                            imageView.callOnClick();
                        }
                        pl.V3(imageView, true, 0.1f, true, true);
                        break;
                    } else if (imageView.getVisibility() != 8 && TextUtils.isEmpty(editable)) {
                        pl.V3(imageView, false, 0.1f, true, true);
                        break;
                    }
                }
                break;
            case 2:
                az8 az8Var = (az8) view;
                if (!this.b && editable.length() > 12) {
                    this.b = true;
                    editable.delete(12, editable.length());
                    pl.B3(az8Var);
                    try {
                        az8Var.performHapticFeedback(3, 2);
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
                    float f = pl.q.y / 3.0f;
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

    public zy1(lj6 lj6Var, boolean z) {
        this.a = (byte) 1;
        this.c = lj6Var;
        this.b = z;
    }

    public /* synthetic */ zy1(View view, byte b) {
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
