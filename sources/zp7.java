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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class zp7 extends aq7 {
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final z88 g;
    public String h;
    public Boolean i;

    public zp7() {
        z88 z88Var = new z88();
        z88Var.a = "";
        z88Var.b = null;
        z88Var.c = null;
        z88Var.d = null;
        z88Var.e = false;
        z88Var.f = false;
        this.g = z88Var;
    }

    @Override // aq7
    public final void a(Bundle bundle) {
        super.a(bundle);
        z88 z88Var = this.g;
        bundle.putCharSequence("android.selfDisplayName", z88Var.a);
        bundle.putBundle("android.messagingStyleUser", z88Var.b());
        bundle.putCharSequence("android.hiddenConversationTitle", this.h);
        if (this.h != null && this.i.booleanValue()) {
            bundle.putCharSequence("android.conversationTitle", this.h);
        }
        ArrayList arrayList = this.e;
        if (!arrayList.isEmpty()) {
            bundle.putParcelableArray("android.messages", yp7.a(arrayList));
        }
        ArrayList arrayList2 = this.f;
        if (!arrayList2.isEmpty()) {
            bundle.putParcelableArray("android.messages.historic", yp7.a(arrayList2));
        }
        Boolean bool = this.i;
        if (bool != null) {
            bundle.putBoolean("android.isGroupConversation", bool.booleanValue());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0125  */
    @Override // aq7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(r31 r31Var) {
        boolean booleanValue;
        yp7 yp7Var;
        boolean z;
        int size;
        Notification.Builder builder = (Notification.Builder) r31Var.c;
        rp7 rp7Var = this.a;
        int i = 0;
        if (rp7Var == null || rp7Var.a.getApplicationInfo().targetSdkVersion >= 28 || this.i != null) {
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
            z88 z88Var = this.g;
            Notification.MessagingStyle a = i2 >= 28 ? vp7.a(fo.G(z88Var)) : tp7.b(z88Var.a);
            int size2 = arrayList.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj = arrayList.get(i3);
                i3++;
                tp7.a(a, ((yp7) obj).b());
            }
            if (Build.VERSION.SDK_INT >= 26) {
                ArrayList arrayList2 = this.f;
                int size3 = arrayList2.size();
                while (i < size3) {
                    Object obj2 = arrayList2.get(i);
                    i++;
                    up7.a(a, ((yp7) obj2).b());
                }
            }
            if (this.i.booleanValue() || Build.VERSION.SDK_INT >= 28) {
                tp7.c(a, this.h);
            }
            if (Build.VERSION.SDK_INT >= 28) {
                vp7.b(a, this.i.booleanValue());
            }
            a.setBuilder(builder);
            return;
        }
        int size4 = arrayList.size() - 1;
        while (true) {
            if (size4 >= 0) {
                yp7Var = (yp7) arrayList.get(size4);
                if (!TextUtils.isEmpty(yp7Var.c.a)) {
                    break;
                } else {
                    size4--;
                }
            } else {
                yp7Var = !arrayList.isEmpty() ? (yp7) b00.g(1, arrayList) : null;
            }
        }
        if (this.h != null && this.i.booleanValue()) {
            builder.setContentTitle(this.h);
        } else if (yp7Var != null) {
            builder.setContentTitle("");
            builder.setContentTitle(yp7Var.c.a);
        }
        if (yp7Var != null) {
            builder.setContentText(this.h != null ? d(yp7Var) : yp7Var.a);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (this.h == null) {
            for (int size5 = arrayList.size() - 1; size5 >= 0; size5--) {
                if (((yp7) arrayList.get(size5)).c.a != null) {
                }
            }
            z = false;
            for (size = arrayList.size() - 1; size >= 0; size--) {
                yp7 yp7Var2 = (yp7) arrayList.get(size);
                CharSequence d = z ? d(yp7Var2) : yp7Var2.a;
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

    @Override // aq7
    public final String c() {
        return "androidx.core.app.NotificationCompat$MessagingStyle";
    }

    public final SpannableStringBuilder d(yp7 yp7Var) {
        String str = th0.b;
        th0 th0Var = TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1 ? th0.e : th0.d;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        CharSequence charSequence = yp7Var.c.a;
        int i = -16777216;
        if (TextUtils.isEmpty(charSequence)) {
            charSequence = this.g.a;
            int i2 = this.a.w;
            if (i2 != 0) {
                i = i2;
            }
        }
        SpannableStringBuilder c = th0Var.c(charSequence);
        spannableStringBuilder.append((CharSequence) c);
        spannableStringBuilder.setSpan(new TextAppearanceSpan(null, 0, 0, ColorStateList.valueOf(i), null), spannableStringBuilder.length() - c.length(), spannableStringBuilder.length(), 33);
        CharSequence charSequence2 = yp7Var.a;
        if (charSequence2 == null) {
            charSequence2 = "";
        }
        spannableStringBuilder.append((CharSequence) "  ").append((CharSequence) th0Var.c(charSequence2));
        return spannableStringBuilder;
    }

    public zp7(z88 z88Var) {
        if (!TextUtils.isEmpty(z88Var.a)) {
            this.g = z88Var;
        } else {
            kr5.i("User's name must not be empty.");
            throw null;
        }
    }
}
