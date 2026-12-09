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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class yv7 extends zv7 {
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final ve8 g;
    public String h;
    public Boolean i;

    public yv7() {
        ve8 ve8Var = new ve8();
        ve8Var.a = "";
        ve8Var.b = null;
        ve8Var.c = null;
        ve8Var.d = null;
        ve8Var.e = false;
        ve8Var.f = false;
        this.g = ve8Var;
    }

    @Override // zv7
    public final void a(Bundle bundle) {
        super.a(bundle);
        ve8 ve8Var = this.g;
        bundle.putCharSequence("android.selfDisplayName", ve8Var.a);
        bundle.putBundle("android.messagingStyleUser", ve8Var.b());
        bundle.putCharSequence("android.hiddenConversationTitle", this.h);
        if (this.h != null && this.i.booleanValue()) {
            bundle.putCharSequence("android.conversationTitle", this.h);
        }
        ArrayList arrayList = this.e;
        if (!arrayList.isEmpty()) {
            bundle.putParcelableArray("android.messages", xv7.a(arrayList));
        }
        ArrayList arrayList2 = this.f;
        if (!arrayList2.isEmpty()) {
            bundle.putParcelableArray("android.messages.historic", xv7.a(arrayList2));
        }
        Boolean bool = this.i;
        if (bool != null) {
            bundle.putBoolean("android.isGroupConversation", bool.booleanValue());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0125  */
    @Override // zv7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(z41 z41Var) {
        boolean booleanValue;
        xv7 xv7Var;
        boolean z;
        int size;
        Notification.Builder builder = (Notification.Builder) z41Var.c;
        qv7 qv7Var = this.a;
        int i = 0;
        if (qv7Var == null || qv7Var.a.getApplicationInfo().targetSdkVersion >= 28 || this.i != null) {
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
            ve8 ve8Var = this.g;
            Notification.MessagingStyle a = i2 >= 28 ? uv7.a(fp.G(ve8Var)) : sv7.b(ve8Var.a);
            int size2 = arrayList.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj = arrayList.get(i3);
                i3++;
                sv7.a(a, ((xv7) obj).b());
            }
            if (Build.VERSION.SDK_INT >= 26) {
                ArrayList arrayList2 = this.f;
                int size3 = arrayList2.size();
                while (i < size3) {
                    Object obj2 = arrayList2.get(i);
                    i++;
                    tv7.a(a, ((xv7) obj2).b());
                }
            }
            if (this.i.booleanValue() || Build.VERSION.SDK_INT >= 28) {
                sv7.c(a, this.h);
            }
            if (Build.VERSION.SDK_INT >= 28) {
                uv7.b(a, this.i.booleanValue());
            }
            a.setBuilder(builder);
            return;
        }
        int size4 = arrayList.size() - 1;
        while (true) {
            if (size4 >= 0) {
                xv7Var = (xv7) arrayList.get(size4);
                if (!TextUtils.isEmpty(xv7Var.c.a)) {
                    break;
                } else {
                    size4--;
                }
            } else {
                xv7Var = !arrayList.isEmpty() ? (xv7) k10.g(1, arrayList) : null;
            }
        }
        if (this.h != null && this.i.booleanValue()) {
            builder.setContentTitle(this.h);
        } else if (xv7Var != null) {
            builder.setContentTitle("");
            builder.setContentTitle(xv7Var.c.a);
        }
        if (xv7Var != null) {
            builder.setContentText(this.h != null ? d(xv7Var) : xv7Var.a);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (this.h == null) {
            for (int size5 = arrayList.size() - 1; size5 >= 0; size5--) {
                if (((xv7) arrayList.get(size5)).c.a != null) {
                }
            }
            z = false;
            for (size = arrayList.size() - 1; size >= 0; size--) {
                xv7 xv7Var2 = (xv7) arrayList.get(size);
                CharSequence d = z ? d(xv7Var2) : xv7Var2.a;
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

    @Override // zv7
    public final String c() {
        return "androidx.core.app.NotificationCompat$MessagingStyle";
    }

    public final SpannableStringBuilder d(xv7 xv7Var) {
        String str = bj0.b;
        bj0 bj0Var = TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1 ? bj0.e : bj0.d;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        CharSequence charSequence = xv7Var.c.a;
        int i = -16777216;
        if (TextUtils.isEmpty(charSequence)) {
            charSequence = this.g.a;
            int i2 = this.a.w;
            if (i2 != 0) {
                i = i2;
            }
        }
        SpannableStringBuilder c = bj0Var.c(charSequence);
        spannableStringBuilder.append((CharSequence) c);
        spannableStringBuilder.setSpan(new TextAppearanceSpan(null, 0, 0, ColorStateList.valueOf(i), null), spannableStringBuilder.length() - c.length(), spannableStringBuilder.length(), 33);
        CharSequence charSequence2 = xv7Var.a;
        if (charSequence2 == null) {
            charSequence2 = "";
        }
        spannableStringBuilder.append((CharSequence) "  ").append((CharSequence) bj0Var.c(charSequence2));
        return spannableStringBuilder;
    }

    public yv7(ve8 ve8Var) {
        if (!TextUtils.isEmpty(ve8Var.a)) {
            this.g = ve8Var;
        } else {
            jh6.j("User's name must not be empty.");
            throw null;
        }
    }
}
