// default package

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.ViewGroup;
import android.widget.ImageView;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class yy1 implements TextWatcher {
    public final /* synthetic */ byte a;
    public boolean b;
    public final /* synthetic */ ViewGroup c;

    public yy1(ChatActivityEnterView chatActivityEnterView) {
        this.a = (byte) 0;
        this.c = chatActivityEnterView;
        this.b = true;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        vy1 vy1Var;
        yv1 yv1Var;
        int j;
        byte b = this.a;
        ViewGroup viewGroup = this.c;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) viewGroup;
                if (this.b && !chatActivityEnterView.J3 && chatActivityEnterView.K3 <= 0 && (vy1Var = chatActivityEnterView.I0) != null && vy1Var.hasFocus() && editable != null && !TextUtils.isEmpty(editable.toString().trim()) && (yv1Var = chatActivityEnterView.H3) != null && !yv1Var.C() && !chatActivityEnterView.n6 && chatActivityEnterView.n() != 0 && od.b(chatActivityEnterView.U, chatActivityEnterView.n()) != null) {
                    nm.i3(new jp1(this, (byte) 16), 250L);
                    break;
                }
                break;
            case 1:
                an6 an6Var = (an6) viewGroup;
                ImageView imageView = an6Var.f;
                if (this.b) {
                    if (imageView.getVisibility() != 0 && !TextUtils.isEmpty(editable)) {
                        if (an6Var.H) {
                            imageView.callOnClick();
                        }
                        nm.Y3(imageView, true, 0.1f, true, true);
                        break;
                    } else if (imageView.getVisibility() != 8 && TextUtils.isEmpty(editable)) {
                        nm.Y3(imageView, false, 0.1f, true, true);
                        break;
                    }
                }
                break;
            default:
                pje pjeVar = (pje) viewGroup;
                nje njeVar = pjeVar.v0;
                if (this.b && pjeVar.B0 > 0 && pjeVar.C0 > 0 && !pjeVar.E0 && njeVar.getLayout() != null) {
                    int height = njeVar.getLayout().getHeight();
                    float f = nm.q.y / 3.0f;
                    float f2 = height;
                    if (f2 > f && (j = Utilities.j((int) ((f / f2) * pjeVar.getBaseFontSize()), pjeVar.C0, pjeVar.B0)) != pjeVar.getBaseFontSize()) {
                        pjeVar.setBaseFontSize(j);
                        Runnable runnable = pjeVar.D0;
                        if (runnable != null) {
                            runnable.run();
                        }
                    }
                }
                pjeVar.t();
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

    public yy1(an6 an6Var, boolean z) {
        this.a = (byte) 1;
        this.c = an6Var;
        this.b = z;
    }

    public yy1(pje pjeVar) {
        this.a = (byte) 2;
        this.c = pjeVar;
    }

    private final void a(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void b(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void c(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void d(int i, int i2, int i3, CharSequence charSequence) {
    }
}
