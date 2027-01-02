// default package

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class zq extends ImageView {
    public final jv4 a;
    public final yq b;
    public boolean c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zq(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        f0f.a(context);
        this.c = false;
        bye.a(getContext(), this);
        jv4 jv4Var = new jv4(this);
        this.a = jv4Var;
        jv4Var.h(attributeSet, i);
        yq yqVar = new yq(this);
        this.b = yqVar;
        yqVar.J(attributeSet, i);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        jv4 jv4Var = this.a;
        if (jv4Var != null) {
            jv4Var.b();
        }
        yq yqVar = this.b;
        if (yqVar != null) {
            yqVar.f();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        jv4 jv4Var = this.a;
        if (jv4Var != null) {
            return jv4Var.f();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        jv4 jv4Var = this.a;
        if (jv4Var != null) {
            return jv4Var.g();
        }
        return null;
    }

    public ColorStateList getSupportImageTintList() {
        s24 s24Var;
        yq yqVar = this.b;
        if (yqVar == null || (s24Var = (s24) yqVar.d) == null) {
            return null;
        }
        return (ColorStateList) s24Var.d;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        s24 s24Var;
        yq yqVar = this.b;
        if (yqVar == null || (s24Var = (s24) yqVar.d) == null) {
            return null;
        }
        return (PorterDuff.Mode) s24Var.e;
    }

    @Override // android.widget.ImageView, android.view.View
    public final boolean hasOverlappingRendering() {
        return !(((ImageView) this.b.c).getBackground() instanceof RippleDrawable) && super.hasOverlappingRendering();
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        jv4 jv4Var = this.a;
        if (jv4Var != null) {
            jv4Var.i();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        jv4 jv4Var = this.a;
        if (jv4Var != null) {
            jv4Var.j(i);
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        yq yqVar = this.b;
        if (yqVar != null) {
            yqVar.f();
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        yq yqVar = this.b;
        if (yqVar != null && drawable != null && !this.c) {
            yqVar.b = drawable.getLevel();
        }
        super.setImageDrawable(drawable);
        if (yqVar != null) {
            yqVar.f();
            if (this.c) {
                return;
            }
            ImageView imageView = (ImageView) yqVar.c;
            if (imageView.getDrawable() != null) {
                imageView.getDrawable().setLevel(yqVar.b);
            }
        }
    }

    @Override // android.widget.ImageView
    public void setImageLevel(int i) {
        super.setImageLevel(i);
        this.c = true;
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i) {
        yq yqVar = this.b;
        if (yqVar != null) {
            ImageView imageView = (ImageView) yqVar.c;
            if (i != 0) {
                Drawable a = a1h.a(imageView.getContext(), i);
                if (a != null) {
                    tr3.a(a);
                }
                imageView.setImageDrawable(a);
            } else {
                imageView.setImageDrawable(null);
            }
            yqVar.f();
        }
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        yq yqVar = this.b;
        if (yqVar != null) {
            yqVar.f();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        jv4 jv4Var = this.a;
        if (jv4Var != null) {
            jv4Var.p(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        jv4 jv4Var = this.a;
        if (jv4Var != null) {
            jv4Var.q(mode);
        }
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        yq yqVar = this.b;
        if (yqVar != null) {
            s24 s24Var = (s24) yqVar.d;
            if (s24Var == null) {
                s24Var = new s24();
                yqVar.d = s24Var;
            }
            s24Var.d = colorStateList;
            s24Var.c = true;
            yqVar.f();
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        yq yqVar = this.b;
        if (yqVar != null) {
            s24 s24Var = (s24) yqVar.d;
            if (s24Var == null) {
                s24Var = new s24();
                yqVar.d = s24Var;
            }
            s24Var.e = mode;
            s24Var.b = true;
            yqVar.f();
        }
    }
}
