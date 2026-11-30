// default package

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.ImageView;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class zx1 implements TextWatcher {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ View c;

    public zx1(ChatActivityEnterView chatActivityEnterView) {
        this.a = (byte) 0;
        this.c = chatActivityEnterView;
        this.b = true;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        wx1 wx1Var;
        cv1 cv1Var;
        int j;
        byte b = this.a;
        View view = this.c;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) view;
                if (this.b && !chatActivityEnterView.G3 && chatActivityEnterView.H3 <= 0 && (wx1Var = chatActivityEnterView.F0) != null && wx1Var.hasFocus() && editable != null && !TextUtils.isEmpty(editable.toString().trim()) && (cv1Var = chatActivityEnterView.E3) != null && !cv1Var.x() && !chatActivityEnterView.k6 && chatActivityEnterView.l() != 0 && fc.b(chatActivityEnterView.R, chatActivityEnterView.l()) != null) {
                    hl.e3(new io1(this, (byte) 13), 250L);
                    break;
                }
                break;
            case 1:
                sh6 sh6Var = (sh6) view;
                ImageView imageView = sh6Var.f;
                if (this.b) {
                    if (imageView.getVisibility() != 0 && !TextUtils.isEmpty(editable)) {
                        if (sh6Var.E) {
                            imageView.callOnClick();
                        }
                        hl.U3(imageView, true, 0.1f, true, true);
                        break;
                    } else if (imageView.getVisibility() != 8 && TextUtils.isEmpty(editable)) {
                        hl.U3(imageView, false, 0.1f, true, true);
                        break;
                    }
                }
                break;
            case 2:
                ex8 ex8Var = (ex8) view;
                if (!this.b && editable.length() > 12) {
                    this.b = true;
                    editable.delete(12, editable.length());
                    hl.A3(ex8Var);
                    try {
                        ex8Var.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    this.b = false;
                    break;
                }
                break;
            default:
                ppb ppbVar = (ppb) view;
                npb npbVar = ppbVar.s0;
                if (this.b && ppbVar.y0 > 0 && ppbVar.z0 > 0 && !ppbVar.B0 && npbVar.getLayout() != null) {
                    int height = npbVar.getLayout().getHeight();
                    float f = hl.q.y / 3.0f;
                    float f2 = height;
                    if (f2 > f && (j = Utilities.j((int) ((f / f2) * ppbVar.getBaseFontSize()), ppbVar.z0, ppbVar.y0)) != ppbVar.getBaseFontSize()) {
                        ppbVar.setBaseFontSize(j);
                        Runnable runnable = ppbVar.A0;
                        if (runnable != null) {
                            runnable.run();
                        }
                    }
                }
                ppbVar.t();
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

    public zx1(sh6 sh6Var, boolean z) {
        this.a = (byte) 1;
        this.c = sh6Var;
        this.b = z;
    }

    public /* synthetic */ zx1(View view, byte b) {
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
