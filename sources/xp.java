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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public class xp extends ImageView {
    public final jx4 a;
    public final wp b;
    public boolean c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xp(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        wyb.a(context);
        this.c = false;
        zwb.a(getContext(), this);
        jx4 jx4Var = new jx4(this);
        this.a = jx4Var;
        jx4Var.h(attributeSet, i);
        wp wpVar = new wp(this);
        this.b = wpVar;
        wpVar.t(attributeSet, i);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        jx4 jx4Var = this.a;
        if (jx4Var != null) {
            jx4Var.b();
        }
        wp wpVar = this.b;
        if (wpVar != null) {
            wpVar.c();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        jx4 jx4Var = this.a;
        if (jx4Var != null) {
            return jx4Var.f();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        jx4 jx4Var = this.a;
        if (jx4Var != null) {
            return jx4Var.g();
        }
        return null;
    }

    public ColorStateList getSupportImageTintList() {
        f54 f54Var;
        wp wpVar = this.b;
        if (wpVar == null || (f54Var = (f54) wpVar.d) == null) {
            return null;
        }
        return (ColorStateList) f54Var.c;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        f54 f54Var;
        wp wpVar = this.b;
        if (wpVar == null || (f54Var = (f54) wpVar.d) == null) {
            return null;
        }
        return (PorterDuff.Mode) f54Var.d;
    }

    @Override // android.widget.ImageView, android.view.View
    public final boolean hasOverlappingRendering() {
        return !(((ImageView) this.b.c).getBackground() instanceof RippleDrawable) && super.hasOverlappingRendering();
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        jx4 jx4Var = this.a;
        if (jx4Var != null) {
            jx4Var.i();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        jx4 jx4Var = this.a;
        if (jx4Var != null) {
            jx4Var.j(i);
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        wp wpVar = this.b;
        if (wpVar != null) {
            wpVar.c();
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        wp wpVar = this.b;
        if (wpVar != null && drawable != null && !this.c) {
            wpVar.b = drawable.getLevel();
        }
        super.setImageDrawable(drawable);
        if (wpVar != null) {
            wpVar.c();
            if (this.c) {
                return;
            }
            ImageView imageView = (ImageView) wpVar.c;
            if (imageView.getDrawable() != null) {
                imageView.getDrawable().setLevel(wpVar.b);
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
        wp wpVar = this.b;
        if (wpVar != null) {
            ImageView imageView = (ImageView) wpVar.c;
            if (i != 0) {
                Drawable a = wxd.a(imageView.getContext(), i);
                if (a != null) {
                    dt3.a(a);
                }
                imageView.setImageDrawable(a);
            } else {
                imageView.setImageDrawable(null);
            }
            wpVar.c();
        }
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        wp wpVar = this.b;
        if (wpVar != null) {
            wpVar.c();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        jx4 jx4Var = this.a;
        if (jx4Var != null) {
            jx4Var.p(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        jx4 jx4Var = this.a;
        if (jx4Var != null) {
            jx4Var.q(mode);
        }
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        wp wpVar = this.b;
        if (wpVar != null) {
            f54 f54Var = (f54) wpVar.d;
            if (f54Var == null) {
                f54Var = new f54();
                wpVar.d = f54Var;
            }
            f54Var.c = colorStateList;
            f54Var.b = true;
            wpVar.c();
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        wp wpVar = this.b;
        if (wpVar != null) {
            f54 f54Var = (f54) wpVar.d;
            if (f54Var == null) {
                f54Var = new f54();
                wpVar.d = f54Var;
            }
            f54Var.d = mode;
            f54Var.a = true;
            wpVar.c();
        }
    }
}
