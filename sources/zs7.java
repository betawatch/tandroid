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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class zs7 extends at7 {
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final bc8 g;
    public String h;
    public Boolean i;

    public zs7() {
        bc8 bc8Var = new bc8();
        bc8Var.a = "";
        bc8Var.b = null;
        bc8Var.c = null;
        bc8Var.d = null;
        bc8Var.e = false;
        bc8Var.f = false;
        this.g = bc8Var;
    }

    @Override // at7
    public final void a(Bundle bundle) {
        super.a(bundle);
        bc8 bc8Var = this.g;
        bundle.putCharSequence("android.selfDisplayName", bc8Var.a);
        bundle.putBundle("android.messagingStyleUser", bc8Var.b());
        bundle.putCharSequence("android.hiddenConversationTitle", this.h);
        if (this.h != null && this.i.booleanValue()) {
            bundle.putCharSequence("android.conversationTitle", this.h);
        }
        ArrayList arrayList = this.e;
        if (!arrayList.isEmpty()) {
            bundle.putParcelableArray("android.messages", ys7.a(arrayList));
        }
        ArrayList arrayList2 = this.f;
        if (!arrayList2.isEmpty()) {
            bundle.putParcelableArray("android.messages.historic", ys7.a(arrayList2));
        }
        Boolean bool = this.i;
        if (bool != null) {
            bundle.putBoolean("android.isGroupConversation", bool.booleanValue());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0125  */
    @Override // at7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(o41 o41Var) {
        boolean booleanValue;
        ys7 ys7Var;
        boolean z;
        int size;
        Notification.Builder builder = (Notification.Builder) o41Var.c;
        rs7 rs7Var = this.a;
        int i = 0;
        if (rs7Var == null || rs7Var.a.getApplicationInfo().targetSdkVersion >= 28 || this.i != null) {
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
            bc8 bc8Var = this.g;
            Notification.MessagingStyle a = i2 >= 28 ? vs7.a(so.G(bc8Var)) : ts7.b(bc8Var.a);
            int size2 = arrayList.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj = arrayList.get(i3);
                i3++;
                ts7.a(a, ((ys7) obj).b());
            }
            if (Build.VERSION.SDK_INT >= 26) {
                ArrayList arrayList2 = this.f;
                int size3 = arrayList2.size();
                while (i < size3) {
                    Object obj2 = arrayList2.get(i);
                    i++;
                    us7.a(a, ((ys7) obj2).b());
                }
            }
            if (this.i.booleanValue() || Build.VERSION.SDK_INT >= 28) {
                ts7.c(a, this.h);
            }
            if (Build.VERSION.SDK_INT >= 28) {
                vs7.b(a, this.i.booleanValue());
            }
            a.setBuilder(builder);
            return;
        }
        int size4 = arrayList.size() - 1;
        while (true) {
            if (size4 >= 0) {
                ys7Var = (ys7) arrayList.get(size4);
                if (!TextUtils.isEmpty(ys7Var.c.a)) {
                    break;
                } else {
                    size4--;
                }
            } else {
                ys7Var = !arrayList.isEmpty() ? (ys7) z00.g(1, arrayList) : null;
            }
        }
        if (this.h != null && this.i.booleanValue()) {
            builder.setContentTitle(this.h);
        } else if (ys7Var != null) {
            builder.setContentTitle("");
            builder.setContentTitle(ys7Var.c.a);
        }
        if (ys7Var != null) {
            builder.setContentText(this.h != null ? d(ys7Var) : ys7Var.a);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (this.h == null) {
            for (int size5 = arrayList.size() - 1; size5 >= 0; size5--) {
                if (((ys7) arrayList.get(size5)).c.a != null) {
                }
            }
            z = false;
            for (size = arrayList.size() - 1; size >= 0; size--) {
                ys7 ys7Var2 = (ys7) arrayList.get(size);
                CharSequence d = z ? d(ys7Var2) : ys7Var2.a;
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

    @Override // at7
    public final String c() {
        return "androidx.core.app.NotificationCompat$MessagingStyle";
    }

    public final SpannableStringBuilder d(ys7 ys7Var) {
        String str = qi0.b;
        qi0 qi0Var = TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1 ? qi0.e : qi0.d;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        CharSequence charSequence = ys7Var.c.a;
        int i = -16777216;
        if (TextUtils.isEmpty(charSequence)) {
            charSequence = this.g.a;
            int i2 = this.a.w;
            if (i2 != 0) {
                i = i2;
            }
        }
        SpannableStringBuilder c = qi0Var.c(charSequence);
        spannableStringBuilder.append((CharSequence) c);
        spannableStringBuilder.setSpan(new TextAppearanceSpan(null, 0, 0, ColorStateList.valueOf(i), null), spannableStringBuilder.length() - c.length(), spannableStringBuilder.length(), 33);
        CharSequence charSequence2 = ys7Var.a;
        if (charSequence2 == null) {
            charSequence2 = "";
        }
        spannableStringBuilder.append((CharSequence) "  ").append((CharSequence) qi0Var.c(charSequence2));
        return spannableStringBuilder;
    }

    public zs7(bc8 bc8Var) {
        if (!TextUtils.isEmpty(bc8Var.a)) {
            this.g = bc8Var;
        } else {
            of6.i("User's name must not be empty.");
            throw null;
        }
    }
}
