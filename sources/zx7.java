// default package

import android.app.Notification;
import android.content.res.ColorStateList;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.TextAppearanceSpan;
import java.util.ArrayList;
import java.util.Locale;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class zx7 extends ay7 {
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final gh8 g;
    public String h;
    public Boolean i;

    public zx7() {
        gh8 gh8Var = new gh8();
        gh8Var.a = "";
        gh8Var.b = null;
        gh8Var.c = null;
        gh8Var.d = null;
        gh8Var.e = false;
        gh8Var.f = false;
        this.g = gh8Var;
    }

    @Override // ay7
    public final void a(Bundle bundle) {
        super.a(bundle);
        gh8 gh8Var = this.g;
        bundle.putCharSequence("android.selfDisplayName", gh8Var.a);
        bundle.putBundle("android.messagingStyleUser", gh8Var.b());
        bundle.putCharSequence("android.hiddenConversationTitle", this.h);
        if (this.h != null && this.i.booleanValue()) {
            bundle.putCharSequence("android.conversationTitle", this.h);
        }
        ArrayList arrayList = this.e;
        if (!arrayList.isEmpty()) {
            bundle.putParcelableArray("android.messages", yx7.a(arrayList));
        }
        ArrayList arrayList2 = this.f;
        if (!arrayList2.isEmpty()) {
            bundle.putParcelableArray("android.messages.historic", yx7.a(arrayList2));
        }
        Boolean bool = this.i;
        if (bool != null) {
            bundle.putBoolean("android.isGroupConversation", bool.booleanValue());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0125  */
    @Override // ay7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(i51 i51Var) {
        boolean booleanValue;
        yx7 yx7Var;
        boolean z;
        int size;
        Notification.Builder builder = (Notification.Builder) i51Var.c;
        rx7 rx7Var = this.a;
        int i = 0;
        if (rx7Var == null || rx7Var.a.getApplicationInfo().targetSdkVersion >= 28 || this.i != null) {
            Boolean bool = this.i;
            if (bool != null) {
                booleanValue = bool.booleanValue();
            }
            booleanValue = false;
        } else {
            if (this.h != null) {
                booleanValue = true;
            }
            booleanValue = false;
        }
        this.i = Boolean.valueOf(booleanValue);
        int i2 = Build.VERSION.SDK_INT;
        ArrayList arrayList = this.e;
        if (i2 >= 24) {
            gh8 gh8Var = this.g;
            Notification.MessagingStyle a = i2 >= 28 ? vx7.a(sp.G(gh8Var)) : tx7.b(gh8Var.a);
            int size2 = arrayList.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj = arrayList.get(i3);
                i3++;
                tx7.a(a, ((yx7) obj).b());
            }
            if (Build.VERSION.SDK_INT >= 26) {
                ArrayList arrayList2 = this.f;
                int size3 = arrayList2.size();
                while (i < size3) {
                    Object obj2 = arrayList2.get(i);
                    i++;
                    ux7.a(a, ((yx7) obj2).b());
                }
            }
            if (this.i.booleanValue() || Build.VERSION.SDK_INT >= 28) {
                tx7.c(a, this.h);
            }
            if (Build.VERSION.SDK_INT >= 28) {
                vx7.b(a, this.i.booleanValue());
            }
            a.setBuilder(builder);
            return;
        }
        int size4 = arrayList.size() - 1;
        while (true) {
            if (size4 >= 0) {
                yx7Var = (yx7) arrayList.get(size4);
                if (!TextUtils.isEmpty(yx7Var.c.a)) {
                    break;
                } else {
                    size4--;
                }
            } else {
                yx7Var = !arrayList.isEmpty() ? (yx7) h50.g(1, arrayList) : null;
            }
        }
        if (this.h != null && this.i.booleanValue()) {
            builder.setContentTitle(this.h);
        } else if (yx7Var != null) {
            builder.setContentTitle("");
            builder.setContentTitle(yx7Var.c.a);
        }
        if (yx7Var != null) {
            builder.setContentText(this.h != null ? d(yx7Var) : yx7Var.a);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (this.h == null) {
            for (int size5 = arrayList.size() - 1; size5 >= 0; size5--) {
                if (((yx7) arrayList.get(size5)).c.a != null) {
                }
            }
            z = false;
            for (size = arrayList.size() - 1; size >= 0; size--) {
                yx7 yx7Var2 = (yx7) arrayList.get(size);
                CharSequence d = z ? d(yx7Var2) : yx7Var2.a;
                if (size != arrayList.size() - 1) {
                    spannableStringBuilder.insert(0, (CharSequence) "\n");
                }
                spannableStringBuilder.insert(0, d);
            }
            new Notification.BigTextStyle(builder).setBigContentTitle(null).bigText(spannableStringBuilder);
        }
        z = true;
        while (size >= 0) {
        }
        new Notification.BigTextStyle(builder).setBigContentTitle(null).bigText(spannableStringBuilder);
    }

    @Override // ay7
    public final String c() {
        return "androidx.core.app.NotificationCompat$MessagingStyle";
    }

    public final SpannableStringBuilder d(yx7 yx7Var) {
        String str = sj0.b;
        sj0 sj0Var = TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1 ? sj0.e : sj0.d;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        CharSequence charSequence = yx7Var.c.a;
        int i = -16777216;
        if (TextUtils.isEmpty(charSequence)) {
            charSequence = this.g.a;
            int i2 = this.a.w;
            if (i2 != 0) {
                i = i2;
            }
        }
        SpannableStringBuilder c = sj0Var.c(charSequence);
        spannableStringBuilder.append((CharSequence) c);
        spannableStringBuilder.setSpan(new TextAppearanceSpan(null, 0, 0, ColorStateList.valueOf(i), null), spannableStringBuilder.length() - c.length(), spannableStringBuilder.length(), 33);
        CharSequence charSequence2 = yx7Var.a;
        if (charSequence2 == null) {
            charSequence2 = "";
        }
        spannableStringBuilder.append((CharSequence) "  ").append((CharSequence) sj0Var.c(charSequence2));
        return spannableStringBuilder;
    }

    public zx7(gh8 gh8Var) {
        if (!TextUtils.isEmpty(gh8Var.a)) {
            this.g = gh8Var;
        } else {
            ej6.j("User's name must not be empty.");
            throw null;
        }
    }
}
