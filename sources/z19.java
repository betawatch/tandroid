// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import j$.time.LocalDate;
import j$.time.Period;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.UserInfoActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class z19 extends bh9 {
    public final Context c;
    public final HashMap d = new HashMap();
    public final /* synthetic */ ProfileActivity e;

    public z19(ProfileActivity profileActivity, Context context) {
        this.e = profileActivity;
        this.c = context;
    }

    @Override // gh9
    public final void A(ci9 ci9Var) {
        int b = ci9Var.b();
        ProfileActivity profileActivity = this.e;
        if (b == profileActivity.S2) {
            profileActivity.Q2 = null;
        }
    }

    @Override // bh9
    public final boolean D(ci9 ci9Var) {
        ProfileActivity profileActivity = this.e;
        if (profileActivity.j3 != -1) {
            int b = ci9Var.b();
            if (b != profileActivity.j3 && b != profileActivity.X2 && b != profileActivity.l3 && b != profileActivity.k3 && b != profileActivity.Z2 && b != profileActivity.a3 && b != profileActivity.D3 && b != profileActivity.m3 && b != profileActivity.n3 && b != profileActivity.u3 && b != profileActivity.r3 && b != profileActivity.o3 && b != profileActivity.q3 && b != profileActivity.v3 && b != profileActivity.w3 && b != profileActivity.z3 && b != profileActivity.A3 && b != profileActivity.B3 && b != profileActivity.C3 && b != profileActivity.S2 && b != profileActivity.g4 && b != profileActivity.i4 && b != profileActivity.m4 && b != profileActivity.l4 && b != profileActivity.p3 && b != profileActivity.Y2 && b != profileActivity.U2 && b != profileActivity.j4 && b != profileActivity.k4 && b != profileActivity.w4) {
                return false;
            }
        } else {
            View view = ci9Var.a;
            if (view instanceof q9f) {
                Object currentObject = ((q9f) view).getCurrentObject();
                if ((currentObject instanceof k2d) && faf.D((k2d) currentObject)) {
                    return false;
                }
            }
            int i = ci9Var.f;
            if (i == 1 || i == 5 || i == 7 || i == 11 || i == 31 || i == 28 || i == 12 || i == 13 || i == 9 || i == 10 || i == 25 || i == 34 || i == 32) {
                return false;
            }
        }
        return true;
    }

    public final CharSequence E(String str, ArrayList arrayList, String str2) {
        if (arrayList != null) {
            ArrayList arrayList2 = new ArrayList(arrayList);
            int i = 0;
            while (i < arrayList2.size()) {
                if (!((a4d) arrayList2.get(i)).active || (str != null && str.equals(((a4d) arrayList2.get(i)).username))) {
                    arrayList2.remove(i);
                    i--;
                }
                i++;
            }
            if (arrayList2.size() > 0) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    a4d a4dVar = (a4d) arrayList2.get(i2);
                    SpannableString spannableString = new SpannableString(h50.i("@", a4dVar.username));
                    HashMap hashMap = this.d;
                    ClickableSpan clickableSpan = (ClickableSpan) hashMap.get(a4dVar);
                    if (clickableSpan == null) {
                        r19 r19Var = new r19(this, a4dVar, a4dVar.username);
                        hashMap.put(a4dVar, r19Var);
                        clickableSpan = r19Var;
                    }
                    spannableString.setSpan(clickableSpan, 0, spannableString.length(), 33);
                    spannableString.setSpan(new bt4(yle.Rc, this.e.D0), 0, spannableString.length(), 33);
                    spannableStringBuilder.append((CharSequence) spannableString);
                    if (i2 < arrayList2.size() - 1) {
                        spannableStringBuilder.append((CharSequence) ", ");
                    }
                }
                String M0 = fj6.M0(2131743083, null);
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(M0);
                int indexOf = M0.indexOf("%1$s");
                if (indexOf >= 0) {
                    spannableStringBuilder2.replace(indexOf, indexOf + 4, (CharSequence) spannableStringBuilder);
                }
                return spannableStringBuilder2;
            }
        }
        return str2;
    }

    @Override // gh9
    public final int b() {
        return this.e.R2;
    }

    @Override // gh9
    public final int d(int i) {
        int i2;
        int i3;
        int i4;
        ProfileActivity profileActivity = this.e;
        if (i == profileActivity.H3 || i == profileActivity.E4 || i == profileActivity.i3 || i == profileActivity.W2 || i == profileActivity.t3 || i == profileActivity.y3 || i == profileActivity.y4) {
            return 1;
        }
        if (i == profileActivity.K3 || i == profileActivity.M3 || i == profileActivity.X2 || i == profileActivity.Y2) {
            return 2;
        }
        if (i == profileActivity.P3 || i == profileActivity.Z2) {
            return 19;
        }
        if (i == profileActivity.L3) {
            return 30;
        }
        if (i == profileActivity.N3 || i == profileActivity.O3 || i == profileActivity.a3) {
            return 3;
        }
        if (i == profileActivity.B4 || i == profileActivity.C4 || i == profileActivity.Z3 || i == profileActivity.b4 || i == profileActivity.a4 || i == profileActivity.I4 || i == profileActivity.J4 || i == profileActivity.K4 || i == profileActivity.L4 || i == profileActivity.R4 || i == profileActivity.H4 || i == profileActivity.X4 || i == profileActivity.W4 || i == profileActivity.Y3 || i == profileActivity.j3 || i == profileActivity.l3 || i == profileActivity.k3 || i == profileActivity.m3 || i == profileActivity.n3 || i == profileActivity.u3 || i == profileActivity.r3 || i == profileActivity.o3 || i == profileActivity.q3 || i == profileActivity.v3 || i == profileActivity.w3 || i == profileActivity.z3 || i == profileActivity.A3 || i == profileActivity.B3 || i == profileActivity.C3 || i == profileActivity.S2 || i == profileActivity.g4 || i == profileActivity.e4 || i == profileActivity.d4 || i == profileActivity.p3 || i == profileActivity.m4 || i == profileActivity.l4 || i == profileActivity.M4 || i == profileActivity.N4 || i == profileActivity.O4) {
            return 4;
        }
        i2 = profileActivity.botPermissionLocation;
        if (i == i2) {
            return 4;
        }
        i3 = profileActivity.botPermissionBiometry;
        if (i == i3) {
            return 4;
        }
        i4 = profileActivity.botPermissionEmojiStatus;
        if (i == i4 || i == profileActivity.k4) {
            return 4;
        }
        if (i == profileActivity.Q3) {
            return 5;
        }
        if (i == profileActivity.R3) {
            return 6;
        }
        if (i == profileActivity.U3) {
            return 20;
        }
        if (i == profileActivity.Y4 || i == profileActivity.S4 || i == profileActivity.x4 || i == profileActivity.D4 || i == profileActivity.h3 || i == profileActivity.s3 || i == profileActivity.x3 || i == profileActivity.T2 || i == profileActivity.f3 || i == profileActivity.b3 || i == profileActivity.n4 || i == profileActivity.c4 || i == profileActivity.f4 || i == profileActivity.V2 || i == profileActivity.d3 || i == profileActivity.Q4 || i == profileActivity.A4 || i == profileActivity.P4 || i == profileActivity.v4) {
            return 7;
        }
        if (i >= profileActivity.F4 && i < profileActivity.G4) {
            return 8;
        }
        if (i == profileActivity.E3) {
            return 11;
        }
        if (i == profileActivity.F3) {
            return 31;
        }
        if (i == profileActivity.G3) {
            return 12;
        }
        if (i == profileActivity.V4) {
            return 13;
        }
        if (i == profileActivity.D3) {
            return 14;
        }
        if (i == profileActivity.g3 || i == profileActivity.e3 || i == profileActivity.c3) {
            return 15;
        }
        if (i == profileActivity.h4) {
            return 17;
        }
        if (i == profileActivity.i4) {
            return 18;
        }
        if (i == profileActivity.j4) {
            return 24;
        }
        if (i == profileActivity.T3) {
            return 21;
        }
        if (i == profileActivity.S3) {
            return 22;
        }
        if (i == profileActivity.U2) {
            return 23;
        }
        if (i == profileActivity.o4) {
            return 25;
        }
        if (i == profileActivity.p4) {
            return 34;
        }
        if (i >= profileActivity.q4 && i < profileActivity.r4) {
            return 35;
        }
        if (i == profileActivity.s4) {
            return 4;
        }
        if (i == profileActivity.V3 || i == profileActivity.X3 || i == profileActivity.t4) {
            return 26;
        }
        if (i == profileActivity.u4) {
            return 32;
        }
        if (i == profileActivity.w4) {
            return 33;
        }
        if (i == profileActivity.W3) {
            return 27;
        }
        return (i == profileActivity.I3 || i == profileActivity.J3) ? 28 : 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:310:0x069e  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x06ac  */
    /* JADX WARN: Removed duplicated region for block: B:731:0x1068  */
    /* JADX WARN: Removed duplicated region for block: B:734:0x106c  */
    /* JADX WARN: Removed duplicated region for block: B:763:0x1108  */
    /* JADX WARN: Removed duplicated region for block: B:766:0x111c  */
    /* JADX WARN: Removed duplicated region for block: B:784:0x1145  */
    /* JADX WARN: Removed duplicated region for block: B:807:0x1176  */
    /* JADX WARN: Removed duplicated region for block: B:808:0x110e  */
    @Override // gh9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ci9 ci9Var, int i) {
        int i2;
        String L0;
        CharSequence charSequence;
        String str;
        int i3;
        String str2;
        boolean z;
        String str3;
        String str4;
        String str5;
        String str6;
        boolean z2;
        a4d a4dVar;
        String str7;
        int i4;
        CharSequence i0;
        String L02;
        String str8;
        byte b;
        int i5;
        int i6;
        int i7;
        int i8;
        boolean z3;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        boolean z4;
        String L03;
        boolean z5;
        String str9;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        ctc ctcVar;
        ctc ctcVar2;
        wtb wtbVar;
        k2d b2;
        ctc ctcVar3;
        k2d b22;
        int i18;
        int i19;
        ProfileActivity profileActivity = this.e;
        ArrayList arrayList = profileActivity.d5;
        HashSet hashSet = profileActivity.w5;
        int i20 = ci9Var.f;
        View view = ci9Var.a;
        String str10 = "";
        String str11 = null;
        r11 = null;
        String str12 = null;
        TLRPC.ChatParticipant chatParticipant = null;
        final byte b3 = 0;
        switch (i20) {
            case 1:
                bm5 bm5Var = (bm5) view;
                if (i == profileActivity.H3) {
                    if (!qe2.T(profileActivity.I2) || profileActivity.I2.megagroup || profileActivity.O3 == -1) {
                        bm5Var.setText(fj6.L0(2131748839));
                    } else {
                        bm5Var.setText(fj6.L0(2131745757));
                    }
                } else if (i == profileActivity.E4) {
                    bm5Var.setText(fj6.L0(2131752308));
                } else if (i == profileActivity.i3) {
                    bm5Var.setText(fj6.L0(2131745512));
                } else if (i == profileActivity.W2) {
                    bm5Var.setText(fj6.L0(2131754705));
                } else if (i == profileActivity.t3) {
                    bm5Var.setText(fj6.L0(2131745002));
                } else if (i == profileActivity.y3) {
                    bm5Var.setText(fj6.L0(2131745009));
                } else if (i == profileActivity.y4) {
                    bm5Var.setText(fj6.L0(2131752951));
                }
                int themedColor = profileActivity.getThemedColor(yle.F6);
                RectF rectF = ProfileActivity.o7;
                bm5Var.setTextColor(themedColor);
                break;
            case 2:
            case 19:
            case ex7.S /* 30 */:
                zie zieVar = (zie) view;
                if (i == profileActivity.Y2) {
                    l2d c2 = profileActivity.getMessagesController().c2(profileActivity.h1);
                    if (c2 != null && c2.birthday != null) {
                        boolean e = ml0.e(c2);
                        osb osbVar = c2.birthday;
                        boolean z12 = (osbVar.flags & 1) != 0;
                        int years = z12 ? Period.between(LocalDate.of(osbVar.year, osbVar.month, osbVar.day), LocalDate.now()).getYears() : -1;
                        String l0 = UserInfoActivity.l0(c2.birthday);
                        zieVar.c(oz3.q(z12 ? fj6.G(years, e ? "ProfileBirthdayTodayValueYear" : "ProfileBirthdayValueYear", l0) : fj6.Z(e ? 2131746254 : 2131746251, l0), zieVar.a, new n19(this, ci9Var, i, b3)), fj6.L0(e ? 2131746255 : 2131746257), (!profileActivity.t1 && profileActivity.S3 == -1 && profileActivity.T3 == -1) ? false : true);
                        if (!profileActivity.v1 && e && !profileActivity.getMessagesController().S3()) {
                            b = 1;
                            z = false;
                            b3 = b;
                        }
                    }
                    b = 0;
                    z = false;
                    b3 = b;
                } else {
                    if (i == profileActivity.K3) {
                        k2d b23 = profileActivity.getMessagesController().b2(Long.valueOf(profileActivity.h1));
                        if (b23 != null) {
                            if (!TextUtils.isEmpty(profileActivity.r5)) {
                                L02 = mob.l(new StringBuilder("+"), profileActivity.r5, kh8.g());
                                str8 = profileActivity.r5;
                            } else if (!TextUtils.isEmpty(b23.phone)) {
                                String l = mob.l(new StringBuilder("+"), b23.phone, kh8.g());
                                str8 = b23.phone;
                                L02 = l;
                            }
                            boolean z13 = str8 == null && str8.matches("888\\d{8}");
                            profileActivity.p5 = z13;
                            zieVar.c(L02, fj6.L0(!z13 ? 2131754204 : 2131746823), false);
                        }
                        L02 = fj6.L0(2131746826);
                        str8 = null;
                        if (str8 == null) {
                        }
                        profileActivity.p5 = z13;
                        zieVar.c(L02, fj6.L0(!z13 ? 2131754204 : 2131746823), false);
                    } else if (i == profileActivity.L3) {
                        l2d c22 = profileActivity.getMessagesController().c2(profileActivity.h1);
                        if (c22 != null) {
                            TLRPC.TL_textWithEntities tL_textWithEntities = c22.note;
                            i4 = ((e) profileActivity).currentAccount;
                            if (t9f.h(i4).p()) {
                                i0 = dc7.i0(tL_textWithEntities, false);
                                if (!(i0 instanceof SpannableStringBuilder)) {
                                    i0 = new SpannableStringBuilder(i0);
                                }
                                nm.c((SpannableStringBuilder) i0, 1, false, false);
                            } else {
                                i0 = dc7.i0(dc7.N5(tL_textWithEntities), false);
                            }
                            zieVar.d(i0, fj6.L0(2131746181), fj6.L0(2131746180));
                        }
                    } else if (i == profileActivity.P3) {
                        ArrayList arrayList2 = new ArrayList();
                        if (profileActivity.h1 != 0) {
                            k2d b24 = profileActivity.getMessagesController().b2(Long.valueOf(profileActivity.h1));
                            if (b24 != null) {
                                arrayList2.addAll(b24.usernames);
                                if (!TextUtils.isEmpty(b24.username)) {
                                    a4dVar = gj3.b(b24.username, arrayList2);
                                    str5 = b24.username;
                                    ArrayList arrayList3 = b24 != null ? new ArrayList() : new ArrayList(b24.usernames);
                                    if (TextUtils.isEmpty(str5)) {
                                        int i21 = 0;
                                        while (true) {
                                            if (i21 < arrayList3.size()) {
                                                a4d a4dVar2 = (a4d) arrayList3.get(i21);
                                                if (a4dVar2 == null || !a4dVar2.active || TextUtils.isEmpty(a4dVar2.username)) {
                                                    i21++;
                                                } else {
                                                    str5 = a4dVar2.username;
                                                    a4dVar = a4dVar2;
                                                }
                                            }
                                        }
                                    }
                                    String L04 = fj6.L0(2131743089);
                                    if (str5 == null) {
                                        String concat = "@".concat(str5);
                                        if (a4dVar == null || a4dVar.editable) {
                                            str7 = concat;
                                        } else {
                                            SpannableString spannableString = new SpannableString(concat);
                                            HashMap hashMap = this.d;
                                            ClickableSpan clickableSpan = (ClickableSpan) hashMap.get(a4dVar);
                                            if (clickableSpan == null) {
                                                r19 r19Var = new r19(this, a4dVar, a4dVar.username);
                                                hashMap.put(a4dVar, r19Var);
                                                clickableSpan = r19Var;
                                            }
                                            spannableString.setSpan(clickableSpan, 0, spannableString.length(), 33);
                                            str7 = spannableString;
                                        }
                                    } else {
                                        str7 = "—";
                                    }
                                    z = !profileActivity.v1;
                                    ArrayList arrayList4 = arrayList3;
                                    str3 = str7;
                                    arrayList2 = arrayList4;
                                    str4 = L04;
                                }
                            }
                            a4dVar = null;
                            str5 = null;
                            if (b24 != null) {
                            }
                            if (TextUtils.isEmpty(str5)) {
                            }
                            String L042 = fj6.L0(2131743089);
                            if (str5 == null) {
                            }
                            z = !profileActivity.v1;
                            ArrayList arrayList42 = arrayList3;
                            str3 = str7;
                            arrayList2 = arrayList42;
                            str4 = L042;
                        } else if (profileActivity.I2 != null) {
                            bxb O0 = profileActivity.getMessagesController().O0(Long.valueOf(profileActivity.i1));
                            String K = qe2.K(O0, false);
                            if (O0 != null) {
                                arrayList2.addAll(O0.usernames);
                            }
                            if (qe2.t0(O0)) {
                                z2 = !profileActivity.v1;
                                StringBuilder sb = new StringBuilder();
                                nu8.A(profileActivity.getMessagesController().S2, "/", K, sb);
                                String str13 = str10;
                                if (profileActivity.j1 != 0) {
                                    str13 = "/" + profileActivity.j1;
                                }
                                sb.append(str13);
                                str6 = sb.toString();
                                str4 = fj6.L0(2131748791);
                            } else {
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append(profileActivity.getMessagesController().S2);
                                sb2.append("/c/");
                                sb2.append(profileActivity.i1);
                                String str14 = str10;
                                if (profileActivity.j1 != 0) {
                                    str14 = "/" + profileActivity.j1;
                                }
                                sb2.append(str14);
                                String sb3 = sb2.toString();
                                str4 = fj6.L0(2131748787);
                                str6 = sb3;
                                z2 = false;
                            }
                            str5 = K;
                            z = z2;
                            str3 = str6;
                        } else {
                            arrayList2 = new ArrayList();
                            z = false;
                            str3 = "";
                            str4 = str3;
                            str5 = null;
                        }
                        zieVar.c(str3, E(str5, arrayList2, str4), profileActivity.J3 == -1 && !(!profileActivity.t1 && profileActivity.S3 == -1 && profileActivity.T3 == -1) && profileActivity.Y2 < 0);
                    } else if (i == profileActivity.M3) {
                        dxb dxbVar = profileActivity.y2;
                        if (dxbVar != null) {
                            qwb qwbVar = dxbVar.location;
                            if (qwbVar instanceof rwb) {
                                zieVar.c(((rwb) qwbVar).address, fj6.L0(2131753914), false);
                            }
                        }
                    } else if (i == profileActivity.X2) {
                        i3 = ((e) profileActivity).currentAccount;
                        k2d f = t9f.h(i3).f();
                        zieVar.c((f == null || (str2 = f.phone) == null || str2.length() == 0) ? fj6.L0(2131747364) : mob.l(new StringBuilder("+"), f.phone, kh8.g()), fj6.L0(2131743675), true);
                        zieVar.setContentDescriptionValueFirst(false);
                    } else if (i == profileActivity.Z2) {
                        i2 = ((e) profileActivity).currentAccount;
                        k2d f2 = t9f.h(i2).f();
                        String L05 = fj6.L0(2131743089);
                        if (f2 == null || f2.usernames.size() <= 0) {
                            String p = faf.p(f2);
                            if (f2 == null || TextUtils.isEmpty(p)) {
                                L0 = fj6.L0(2131743076);
                                charSequence = L05;
                            } else {
                                L0 = h50.i("@", p);
                                charSequence = L05;
                            }
                        } else {
                            int i22 = 0;
                            while (true) {
                                if (i22 < f2.usernames.size()) {
                                    a4d a4dVar3 = f2.usernames.get(i22);
                                    if (a4dVar3 == null || !a4dVar3.active || TextUtils.isEmpty(a4dVar3.username)) {
                                        i22++;
                                    } else {
                                        str = a4dVar3.username;
                                    }
                                } else {
                                    str = null;
                                }
                            }
                            if (str == null) {
                                str = f2.username;
                            }
                            L0 = (str == null || TextUtils.isEmpty(str)) ? fj6.L0(2131743076) : "@".concat(str);
                            charSequence = E(str, f2.usernames, L05);
                        }
                        zieVar.c(L0, charSequence, true);
                        zieVar.setContentDescriptionValueFirst(true);
                    }
                    z = false;
                }
                if (b3 != 0) {
                    Drawable drawable = zieVar.getContext().getDrawable(R.drawable.msg_input_gift);
                    int themedColor2 = profileActivity.getThemedColor(yle.P6);
                    RectF rectF2 = ProfileActivity.o7;
                    drawable.setColorFilter(new PorterDuffColorFilter(themedColor2, PorterDuff.Mode.MULTIPLY));
                    profileActivity.j7 = drawable;
                    if (faf.c(profileActivity.z2)) {
                        zieVar.setImage(null);
                        zieVar.setImageClickListener(null);
                    } else {
                        zieVar.b(drawable, fj6.L0(2131749369));
                        zieVar.setImageClickListener(new jz8(profileActivity, (byte) 12));
                    }
                } else if (z) {
                    Drawable drawable2 = zieVar.getContext().getDrawable(R.drawable.header_qr_24);
                    int themedColor3 = profileActivity.getThemedColor(yle.p8);
                    RectF rectF3 = ProfileActivity.o7;
                    drawable2.setColorFilter(new PorterDuffColorFilter(themedColor3, PorterDuff.Mode.MULTIPLY));
                    profileActivity.k7 = drawable2;
                    zieVar.b(drawable2, fj6.L0(2131750352));
                    zieVar.setImageClickListener(new jz8(profileActivity, (byte) 12));
                } else {
                    zieVar.setImage(null);
                    zieVar.setImageClickListener(null);
                }
                zieVar.setTag(Integer.valueOf(i));
                zieVar.a.setLoading(profileActivity.x5);
                zieVar.b.setLoading(profileActivity.x5);
                break;
            case 3:
                s1 s1Var = (s1) view;
                if (i == profileActivity.N3) {
                    k2d k2dVar = profileActivity.z2.user;
                    if (k2dVar == null) {
                        k2dVar = profileActivity.getMessagesController().b2(Long.valueOf(profileActivity.z2.id));
                    }
                    s1Var.f(profileActivity.z2.about, fj6.L0(2131743180), profileActivity.v2 || !(k2dVar == null || !k2dVar.premium || profileActivity.z2.about == null));
                    break;
                } else if (i == profileActivity.O3) {
                    String str15 = profileActivity.y2.about;
                    while (str15.contains("\n\n\n")) {
                        str15 = str15.replace("\n\n\n", "\n\n");
                    }
                    s1Var.f(str15, fj6.L0(2131751382), qe2.T(profileActivity.I2) && !profileActivity.I2.megagroup);
                    break;
                } else if (i == profileActivity.a3) {
                    l2d l2dVar = profileActivity.z2;
                    if (l2dVar == null || !TextUtils.isEmpty(l2dVar.about)) {
                        l2d l2dVar2 = profileActivity.z2;
                        s1Var.f(l2dVar2 == null ? fj6.L0(2131748415) : l2dVar2.about, fj6.L0(2131743180), profileActivity.getUserConfig().p());
                        l2d l2dVar3 = profileActivity.z2;
                        profileActivity.D2 = l2dVar3 != null ? l2dVar3.about : null;
                    } else {
                        s1Var.f(fj6.L0(2131743180), fj6.L0(2131743179), false);
                        profileActivity.D2 = null;
                    }
                    s1Var.setMoreButtonDisabled(true);
                    break;
                }
                break;
            case 4:
            case 18:
            case 24:
                pie pieVar = (pie) view;
                int i23 = yle.g6;
                int i24 = yle.A6;
                pieVar.g(i23, i24);
                pieVar.setTag(Integer.valueOf(i24));
                if (i == profileActivity.B4) {
                    int i25 = profileActivity.getMessagesController().c1(Integer.valueOf(gj3.h(profileActivity.l1))).ttl;
                    pieVar.q(fj6.L0(2131748193), i25 == 0 ? fj6.L0(2131744884) : fj6.c0(i25), false, false);
                } else if (i == profileActivity.W4) {
                    pieVar.k(fj6.L0(2131743326), false);
                    pieVar.g(-1, yle.j7);
                } else if (i == profileActivity.C4) {
                    qs5 qs5Var = new qs5();
                    TLRPC.EncryptedChat c1 = profileActivity.getMessagesController().c1(Integer.valueOf(gj3.h(profileActivity.l1)));
                    byte[] bArr = c1.key_hash;
                    qs5Var.a = bArr;
                    if (bArr == null) {
                        byte[] bArr2 = c1.auth_key;
                        Typeface typeface = nm.a;
                        byte[] bArr3 = new byte[16];
                        System.arraycopy(Utilities.n(bArr2), 0, bArr3, 0, 16);
                        qs5Var.a = bArr3;
                        c1.key_hash = bArr3;
                    }
                    qs5Var.invalidateSelf();
                    pieVar.v(fj6.L0(2131751055), qs5Var, false);
                    pieVar.setValueImageAlignedToValue(true);
                } else if (i == profileActivity.X4) {
                    pieVar.g(-1, yle.i6);
                    if (profileActivity.I2.megagroup) {
                        pieVar.k(fj6.L0(2131746192), false);
                    } else {
                        pieVar.k(fj6.L0(2131746193), false);
                    }
                } else if (i == profileActivity.I4) {
                    dxb dxbVar2 = profileActivity.y2;
                    bxb bxbVar = profileActivity.I2;
                    if (dxbVar2 != null) {
                        if (!qe2.T(bxbVar) || profileActivity.I2.megagroup) {
                            pieVar.s(fj6.L0(2131752308), fj6.E(profileActivity.y2.participants_count, ','), R.drawable.msg_groups, i != profileActivity.S4 + (-1));
                        } else {
                            pieVar.s(fj6.L0(2131752214), fj6.E(profileActivity.y2.participants_count, ','), R.drawable.msg_groups, i != profileActivity.S4 + (-1));
                        }
                    } else if (!qe2.T(bxbVar) || profileActivity.I2.megagroup) {
                        pieVar.o(R.drawable.msg_groups, fj6.L0(2131752308), i != profileActivity.S4 + (-1));
                    } else {
                        pieVar.o(R.drawable.msg_groups, fj6.L0(2131752214), i != profileActivity.S4 + (-1));
                    }
                } else if (i == profileActivity.J4) {
                    if (profileActivity.y2 != null) {
                        pieVar.s(fj6.L0(2131743851), String.format("%d", Integer.valueOf(profileActivity.y2.requests_pending)), R.drawable.msg_requests, i != profileActivity.S4 - 1);
                    }
                } else if (i == profileActivity.K4) {
                    if (profileActivity.y2 != null) {
                        pieVar.s(fj6.L0(2131752454), String.format("%d", Integer.valueOf(profileActivity.y2.admins_count)), R.drawable.msg_admins, i != profileActivity.S4 - 1);
                    } else {
                        pieVar.o(R.drawable.msg_admins, fj6.L0(2131752454), i != profileActivity.S4 - 1);
                    }
                } else if (i == profileActivity.L4) {
                    pieVar.o(R.drawable.msg_customize, fj6.L0(2131752456), i != profileActivity.S4 - 1);
                } else if (i == profileActivity.O4) {
                    i15 = ((e) profileActivity).currentAccount;
                    TL_stars.StarsAmount c = bv0.g(i15).c(-profileActivity.i1);
                    i16 = ((e) profileActivity).currentAccount;
                    long i26 = bv0.g(i16).i(-profileActivity.i1);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    if (i26 > 0) {
                        double d = i26 / 1.0E9d;
                        if (d > 1000.0d) {
                            spannableStringBuilder.append((CharSequence) "TON ").append((CharSequence) nm.p0((int) d, 0));
                        } else {
                            DecimalFormatSymbols decimalFormatSymbols = new DecimalFormatSymbols(Locale.US);
                            decimalFormatSymbols.setDecimalSeparator('.');
                            DecimalFormat decimalFormat = new DecimalFormat("#.##", decimalFormatSymbols);
                            decimalFormat.setMinimumFractionDigits(2);
                            decimalFormat.setMaximumFractionDigits(3);
                            decimalFormat.setGroupingUsed(false);
                            spannableStringBuilder.append((CharSequence) "TON ").append((CharSequence) decimalFormat.format(d));
                        }
                    }
                    if (c.amount > 0) {
                        if (spannableStringBuilder.length() > 0) {
                            spannableStringBuilder.append((CharSequence) " ");
                        }
                        spannableStringBuilder.append((CharSequence) "XTR ").append((CharSequence) l9b.Q0(c, 0.777f, ' '));
                    }
                    pieVar.s(fj6.L0(2131752215), zk1.L(l9b.j1(false, spannableStringBuilder, 0.7f, null), pieVar.getTextView().getPaint(), 1.0f, 0.0f, true), R.drawable.menu_feature_paid, true);
                } else if (i == profileActivity.s4) {
                    pieVar.g(yle.p6, yle.o6);
                    pieVar.o(R.drawable.ai_model_add, fj6.L0(2131754291), false);
                    pieVar.y = 17;
                    pieVar.s = 61;
                } else if (i == profileActivity.M4) {
                    i14 = ((e) profileActivity).currentAccount;
                    TL_stars.StarsAmount c3 = bv0.g(i14).c(profileActivity.h1);
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                    if (c3.amount > 0) {
                        spannableStringBuilder2.append((CharSequence) "XTR ").append((CharSequence) l9b.Q0(c3, 0.777f, ' '));
                    }
                    pieVar.s(fj6.L0(2131753066), zk1.L(l9b.j1(false, spannableStringBuilder2, 0.7f, null), pieVar.getTextView().getPaint(), 1.0f, 0.0f, true), R.drawable.menu_premium_main, true);
                } else if (i == profileActivity.N4) {
                    i13 = ((e) profileActivity).currentAccount;
                    long i27 = bv0.g(i13).i(profileActivity.h1);
                    SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
                    if (i27 > 0) {
                        double d2 = i27 / 1.0E9d;
                        if (d2 > 1000.0d) {
                            spannableStringBuilder3.append((CharSequence) "TON ").append((CharSequence) nm.p0((int) d2, 0));
                        } else {
                            DecimalFormatSymbols decimalFormatSymbols2 = new DecimalFormatSymbols(Locale.US);
                            decimalFormatSymbols2.setDecimalSeparator('.');
                            DecimalFormat decimalFormat2 = new DecimalFormat("#.##", decimalFormatSymbols2);
                            decimalFormat2.setMinimumFractionDigits(2);
                            decimalFormat2.setMaximumFractionDigits(3);
                            decimalFormat2.setGroupingUsed(false);
                            spannableStringBuilder3.append((CharSequence) "TON ").append((CharSequence) decimalFormat2.format(d2));
                        }
                    }
                    pieVar.s(fj6.L0(2131753065), zk1.L(l9b.j1(false, spannableStringBuilder3, 0.7f, null), pieVar.getTextView().getPaint(), 1.0f, 0.0f, true), R.drawable.outline_gram_24, true);
                } else if (i == profileActivity.R4) {
                    if (profileActivity.y2 != null) {
                        String L06 = fj6.L0(2131752389);
                        dxb dxbVar3 = profileActivity.y2;
                        pieVar.s(L06, String.format("%d", Integer.valueOf(Math.max(dxbVar3.banned_count, dxbVar3.kicked_count))), R.drawable.msg_user_remove, i != profileActivity.S4 - 1);
                    } else {
                        pieVar.o(R.drawable.msg_user_remove, fj6.L0(2131752389), i != profileActivity.S4 - 1);
                    }
                } else if (i == profileActivity.H4) {
                    pieVar.g(i23, i24);
                    int i28 = i + 1;
                    pieVar.o(R.drawable.msg_contact_add, fj6.L0(2131754394), profileActivity.S4 == -1 || (i28 >= profileActivity.F4 && i28 < profileActivity.G4));
                } else if (i == profileActivity.Y3) {
                    pieVar.k(fj6.L0(2131745122), true);
                } else if (i == profileActivity.d4) {
                    pieVar.o(R.drawable.msg_contact_add, fj6.L0(2131754370), false);
                    pieVar.g(i23, i24);
                } else if (i == profileActivity.a4) {
                    pieVar.o(R.drawable.menu_reaction_delete_24, fj6.L0(2131751430), false);
                    pieVar.g(yle.k7, yle.j7);
                } else if (i == profileActivity.b4) {
                    bxb O02 = profileActivity.getMessagesController().O0(Long.valueOf(-profileActivity.o5));
                    if (O02 == null || !qe2.w(2, O02)) {
                        pieVar.o(R.drawable.msg_report, fj6.L0(2131745740), false);
                    } else {
                        pieVar.o(R.drawable.msg_block2, fj6.L0(2131745739), false);
                    }
                    pieVar.g(yle.k7, yle.j7);
                } else if (i == profileActivity.Z3) {
                    pieVar.k(fj6.L0(2131745715), false);
                    int i29 = yle.j7;
                    pieVar.g(-1, i29);
                    pieVar.g(-1, i29);
                } else if (i == profileActivity.k3) {
                    pieVar.u(fj6.L0(2131748696), fj6.j0(), false, R.drawable.msg2_language, false);
                    pieVar.setImageLeft(23);
                } else if (i == profileActivity.j3) {
                    pieVar.o(R.drawable.msg2_notifications, fj6.L0(2131747454), true);
                } else if (i == profileActivity.l3) {
                    pieVar.o(R.drawable.msg2_secret, fj6.L0(2131746304), true);
                } else if (i == profileActivity.m3) {
                    pieVar.o(R.drawable.msg2_data, fj6.L0(2131751600), true);
                } else if (i == profileActivity.n3) {
                    pieVar.o(R.drawable.msg2_discussion, fj6.L0(2131752134), true);
                } else if (i == profileActivity.o3) {
                    pieVar.o(R.drawable.msg2_folder, fj6.L0(2131750614), true);
                } else if (i == profileActivity.q3) {
                    pieVar.o(R.drawable.msg2_sticker, fj6.L0(2131744277), true);
                } else if (i == profileActivity.p3) {
                    pieVar.o(R.drawable.msg2_battery, fj6.L0(2131746599), true);
                } else if (i == profileActivity.u3) {
                    pieVar.o(R.drawable.msg2_ask_question, fj6.L0(2131753939), true);
                } else if (i == profileActivity.v3) {
                    pieVar.o(R.drawable.msg2_help, fj6.L0(2131743657), true);
                } else if (i == profileActivity.w3) {
                    pieVar.o(R.drawable.msg2_policy, fj6.L0(2131746316), false);
                } else if (i == profileActivity.z3) {
                    pieVar.k(fj6.L0(2131751536), true);
                } else if (i == profileActivity.A3) {
                    pieVar.k(fj6.L0(2131751537), true);
                } else if (i == profileActivity.B3) {
                    pieVar.k(fj6.L0(2131751573), profileActivity.C3 != -1);
                } else if (i == profileActivity.C3) {
                    pieVar.k("Switch Backend", false);
                } else if (i == profileActivity.r3) {
                    pieVar.o(R.drawable.msg2_devices, fj6.L0(2131751378), true);
                } else if (i == profileActivity.S2) {
                    profileActivity.Z.L(86);
                    profileActivity.Z.H();
                    pieVar.p(fj6.L0(2131745039), profileActivity.Z, false);
                    pieVar.g(yle.p6, yle.o6);
                    pieVar.getImageView().setPadding(0, 0, 0, nm.M(8.0f));
                    pieVar.setImageLeft(12);
                    profileActivity.Q2 = pieVar;
                } else if (i == profileActivity.e4) {
                    pieVar.o(R.drawable.msg_contact_add, fj6.L0(2131753006), false);
                    pieVar.g(yle.p6, yle.o6);
                } else if (i == profileActivity.g4) {
                    pieVar.o(R.drawable.msg_groups_create, fj6.L0(2131754365), false);
                } else if (i == profileActivity.i4) {
                    pieVar.p(fj6.L0(2131743646), new bn(nm.M(24.0f), nm.M(24.0f), hv8.d().f), true);
                    pieVar.setImageLeft(23);
                } else if (i == profileActivity.j4) {
                    i12 = ((e) profileActivity).currentAccount;
                    h7b t = h7b.t(i12);
                    long j = t.m().amount;
                    String L07 = fj6.L0(2131748210);
                    CharSequence charSequence2 = str10;
                    if (t.e) {
                        charSequence2 = str10;
                        if (j > 0) {
                            charSequence2 = l9b.P0(t.m(), 0.85f, ' ');
                        }
                    }
                    pieVar.t(L07, charSequence2, new bn(nm.M(24.0f), nm.M(24.0f), hv8.d().h), true);
                    pieVar.setImageLeft(23);
                } else if (i == profileActivity.k4) {
                    i11 = ((e) profileActivity).currentAccount;
                    h7b I = h7b.I(i11);
                    long j2 = I.m().amount;
                    String L08 = fj6.L0(2131747901);
                    CharSequence charSequence3 = str10;
                    if (I.e) {
                        charSequence3 = str10;
                        if (j2 > 0) {
                            charSequence3 = l9b.P0(I.m(), 0.85f, ' ');
                        }
                    }
                    pieVar.s(L08, charSequence3, R.drawable.settings_gram_24, true);
                    pieVar.setImageLeft(23);
                } else if (i == profileActivity.l4) {
                    pieVar.o(R.drawable.menu_shop, fj6.L0(2131743667), true);
                    pieVar.setImageLeft(23);
                } else if (i == profileActivity.m4) {
                    pieVar.o(R.drawable.menu_gift, fj6.L0(2131745162), false);
                    pieVar.setImageLeft(23);
                } else {
                    i5 = profileActivity.botPermissionLocation;
                    if (i == i5) {
                        String L09 = fj6.L0(2131752952);
                        ps0 ps0Var = profileActivity.w2;
                        boolean z14 = ps0Var != null && ps0Var.f();
                        int themedColor4 = profileActivity.getThemedColor(yle.dk);
                        i10 = profileActivity.botPermissionBiometry;
                        pieVar.m(L09, z14, R.drawable.filled_access_location, themedColor4, i10 != -1);
                    } else {
                        i6 = profileActivity.botPermissionBiometry;
                        if (i == i6) {
                            String L010 = fj6.L0(2131752954);
                            qq0 qq0Var = profileActivity.x2;
                            pieVar.m(L010, qq0Var != null && qq0Var.e, R.drawable.filled_access_fingerprint, profileActivity.getThemedColor(yle.gk), false);
                        } else {
                            i7 = profileActivity.botPermissionEmojiStatus;
                            if (i == i7) {
                                String L011 = fj6.L0(2131752953);
                                l2d l2dVar4 = profileActivity.z2;
                                boolean z15 = l2dVar4 != null && l2dVar4.bot_can_manage_emoji_status;
                                int themedColor5 = profileActivity.getThemedColor(yle.bk);
                                i8 = profileActivity.botPermissionLocation;
                                if (i8 == -1) {
                                    i9 = profileActivity.botPermissionBiometry;
                                    if (i9 == -1) {
                                        z3 = false;
                                        pieVar.m(L011, z15, R.drawable.filled_access_sleeping, themedColor5, z3);
                                    }
                                }
                                z3 = true;
                                pieVar.m(L011, z15, R.drawable.filled_access_sleeping, themedColor5, z3);
                            }
                        }
                    }
                }
                ane.U(pieVar.c, yle.C6, profileActivity.D0);
                break;
            case 6:
                qy7 qy7Var = (qy7) view;
                if (i == profileActivity.R3) {
                    i17 = ((e) profileActivity).currentAccount;
                    SharedPreferences A1 = mk7.A1(i17);
                    long j3 = profileActivity.l1;
                    if (j3 == 0) {
                        j3 = profileActivity.h1;
                        if (j3 == 0) {
                            j3 = -profileActivity.i1;
                        }
                    }
                    String p2 = dz7.p(j3, profileActivity.j1, false);
                    boolean z16 = A1.getBoolean("custom_" + p2, false);
                    boolean contains = A1.contains("notify2_" + p2);
                    int h = zt6.h("notify2_", p2, A1, 0);
                    int h2 = zt6.h("notifyuntil_", p2, A1, 0);
                    if (h == 3 && h2 != Integer.MAX_VALUE) {
                        int currentTime = h2 - profileActivity.getConnectionsManager().getCurrentTime();
                        if (currentTime <= 0) {
                            str11 = z16 ? fj6.L0(2131747450) : fj6.L0(2131747424);
                            z5 = true;
                        } else {
                            if (currentTime < 3600) {
                                str11 = fj6.Y(2131742176, "WillUnmuteIn", fj6.G(currentTime / 60, "Minutes", new Object[0]));
                            } else if (currentTime < 86400) {
                                str11 = fj6.Y(2131742176, "WillUnmuteIn", fj6.G((int) Math.ceil((currentTime / 60.0f) / 60.0f), "Hours", new Object[0]));
                            } else if (currentTime < 31536000) {
                                str11 = fj6.Y(2131742176, "WillUnmuteIn", fj6.G((int) Math.ceil(((currentTime / 60.0f) / 60.0f) / 24.0f), "Days", new Object[0]));
                            }
                            z5 = false;
                        }
                    } else if (h == 0) {
                        if (!contains) {
                            z4 = profileActivity.getNotificationsController().w(j3);
                            if (z4) {
                                L03 = fj6.L0(2131747426);
                            } else if (z16) {
                                str11 = fj6.L0(2131747450);
                                z5 = z4;
                            } else {
                                L03 = fj6.L0(2131747424);
                            }
                            str11 = L03;
                            z5 = z4;
                        }
                        z4 = true;
                        if (z4) {
                        }
                        str11 = L03;
                        z5 = z4;
                    } else {
                        if (h != 1) {
                            z4 = false;
                            if (z4) {
                            }
                            str11 = L03;
                            z5 = z4;
                        }
                        z4 = true;
                        if (z4) {
                        }
                        str11 = L03;
                        z5 = z4;
                    }
                    if (str11 == null) {
                        str11 = fj6.L0(2131747426);
                    }
                    if (hashSet != null && !hashSet.isEmpty()) {
                        str11 = String.format(Locale.US, fj6.J0(hashSet.size(), "NotificationTopicExceptionsDesctription"), str11, Integer.valueOf(hashSet.size()));
                    }
                    String str16 = str11;
                    qy7Var.setAnimationsEnabled(profileActivity.A5);
                    qy7Var.b(fj6.L0(2131747456), str16, 0, z5, 0, false, profileActivity.o4 >= 0, false);
                    break;
                }
                break;
            case 7:
                view.setTag(Integer.valueOf(i));
                break;
            case 8:
                q9f q9fVar = (q9f) view;
                try {
                    boolean isEmpty = arrayList.isEmpty();
                    ArrayList arrayList5 = profileActivity.c5;
                    chatParticipant = !isEmpty ? (TLRPC.ChatParticipant) arrayList5.get(((Integer) arrayList.get(i - profileActivity.F4)).intValue()) : (TLRPC.ChatParticipant) arrayList5.get(i - profileActivity.F4);
                } catch (Exception e2) {
                    ug4.f(e2);
                }
                if (chatParticipant != null) {
                    if (chatParticipant instanceof TLRPC.TL_chatChannelParticipant) {
                        TLRPC.ChannelParticipant channelParticipant = ((TLRPC.TL_chatChannelParticipant) chatParticipant).channelParticipant;
                        String str17 = channelParticipant.rank;
                        if (channelParticipant instanceof TLRPC.TL_channelParticipantCreator) {
                            if (TextUtils.isEmpty(str17)) {
                                str17 = fj6.L0(2131752356);
                            }
                            z9 = false;
                            z10 = true;
                            z11 = true;
                        } else if (channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) {
                            if (TextUtils.isEmpty(str17)) {
                                str17 = fj6.L0(2131752457);
                            }
                            z9 = channelParticipant.promoted_by == profileActivity.getUserConfig().e();
                            z11 = false;
                            z10 = true;
                        } else {
                            z9 = false;
                            z10 = false;
                            z11 = false;
                        }
                        z6 = z9;
                        z7 = z10;
                        z8 = z11;
                        str9 = str17;
                    } else {
                        String str18 = chatParticipant.rank;
                        if (chatParticipant instanceof TLRPC.TL_chatParticipantCreator) {
                            if (TextUtils.isEmpty(str18)) {
                                str18 = fj6.L0(2131752356);
                            }
                            str9 = str18;
                            z6 = false;
                            z7 = true;
                            z8 = true;
                        } else if (chatParticipant instanceof TLRPC.TL_chatParticipantAdmin) {
                            if (TextUtils.isEmpty(str18)) {
                                str18 = fj6.L0(2131752457);
                            }
                            z6 = chatParticipant.inviter_id == profileActivity.getUserConfig().e();
                            str9 = str18;
                            z8 = false;
                            z7 = true;
                        } else {
                            str9 = str18;
                            z6 = false;
                            z7 = false;
                            z8 = false;
                        }
                    }
                    k2d b25 = profileActivity.getMessagesController().b2(Long.valueOf(chatParticipant.user_id));
                    q9fVar.a(str9, z7, z8, faf.D(b25) && qe2.h(profileActivity.getMessagesController().O0(Long.valueOf(profileActivity.i1))), new tz5(this, b25, str9, z7, z8, z6, (byte) 1));
                    q9fVar.d(b25, i != profileActivity.G4 + (-1));
                    break;
                }
                break;
            case 12:
                view.requestLayout();
                break;
            case 15:
                hma hmaVar = (hma) view;
                if (i == profileActivity.g3) {
                    hmaVar.setType(1);
                    break;
                } else if (i == profileActivity.e3) {
                    hmaVar.setType(0);
                    break;
                } else if (i == profileActivity.c3) {
                    hmaVar.setType(2);
                    break;
                }
                break;
            case 17:
                ((fje) view).setText(fj6.L0(2131753109));
                break;
            case 20:
                ((tie) view).f(fj6.L0(2131747456), !profileActivity.getMessagesController().s2(profileActivity.a(), profileActivity.j1), false);
                break;
            case 21:
                y49 y49Var = (y49) view;
                l2d l2dVar5 = profileActivity.z2;
                y49Var.a(l2dVar5 != null ? l2dVar5.business_location : null, profileActivity.Q3 < 0 && !profileActivity.v1);
                break;
            case 22:
                t49 t49Var = (t49) view;
                t49Var.setOnTimezoneSwitchClick(new m19(this, (byte) 2));
                l2d l2dVar6 = profileActivity.z2;
                t49Var.a(l2dVar6 != null ? l2dVar6.business_work_hours : null, profileActivity.Z4, profileActivity.a5, (profileActivity.Q3 < 0 && !profileActivity.v1) || profileActivity.T3 >= 0);
                break;
            case 23:
                y29 y29Var = (y29) view;
                bxb O03 = profileActivity.getMessagesController().O0(Long.valueOf(profileActivity.z2.personal_channel_id));
                x29 x29Var = profileActivity.A2;
                y29Var.a(O03, x29Var != null ? x29Var.d : null);
                break;
            case 26:
                fje fjeVar = (fje) view;
                fjeVar.setLinkTextRippleColor(null);
                int i30 = profileActivity.V3;
                if (i != i30 || profileActivity.p4 < 0) {
                    if (i == profileActivity.t4) {
                        fjeVar.setFixedSize(0);
                        fjeVar.setText(fj6.L0(2131754260));
                        break;
                    } else if (i == i30) {
                        profileActivity.getMessagesController().f2(profileActivity.a());
                        l2d l2dVar7 = profileActivity.z2;
                        if (l2dVar7 != null) {
                            wtbVar = l2dVar7.bot_verification;
                        } else {
                            dxb dxbVar4 = profileActivity.y2;
                            wtbVar = dxbVar4 != null ? dxbVar4.bot_verification : null;
                        }
                        Long valueOf = (l2dVar7 == null || !TLObject.hasFlag(l2dVar7.flags2, 33554432)) ? null : Long.valueOf(profileActivity.z2.bot_manager_id);
                        l2d l2dVar8 = profileActivity.z2;
                        clc clcVar = l2dVar8 != null ? l2dVar8.settings : null;
                        k2d b26 = (clcVar == null || clcVar.bot_inviter_id == 0) ? null : profileActivity.getMessagesController().b2(Long.valueOf(clcVar.bot_inviter_id));
                        k2d b27 = (clcVar == null || clcVar.bot_owner_id == 0) ? null : profileActivity.getMessagesController().b2(Long.valueOf(clcVar.bot_owner_id));
                        if (profileActivity.o4 >= 0 || wtbVar != null || valueOf != null || b26 != null || b27 != null) {
                            fjeVar.setFixedSize(0);
                            k2d b28 = profileActivity.getMessagesController().b2(Long.valueOf(profileActivity.h1));
                            boolean z17 = b28 != null && b28.bot && b28.bot_can_edit;
                            SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder();
                            if (profileActivity.o4 >= 0) {
                                spannableStringBuilder4.append(nm.U2(fj6.L0(z17 ? 2131746236 : 2131746238), new f18((Object) this, z17, (byte) 6)));
                                if (wtbVar != null || valueOf != null) {
                                    spannableStringBuilder4.append("\n\n\n");
                                }
                            }
                            if (wtbVar != null) {
                                spannableStringBuilder4.append("x");
                                spannableStringBuilder4.setSpan(new nn(wtbVar.icon, fjeVar.getTextView().getPaint().getFontMetricsInt()), spannableStringBuilder4.length() - 1, spannableStringBuilder4.length(), 33);
                                spannableStringBuilder4.append(" ");
                                SpannableString spannableString2 = new SpannableString(dc7.i0(wtbVar.description, false));
                                try {
                                    nm.c(spannableString2, 1, false, false);
                                    for (URLSpan uRLSpan : (URLSpan[]) spannableString2.getSpans(0, spannableString2.length(), URLSpan.class)) {
                                        int spanStart = spannableString2.getSpanStart(uRLSpan);
                                        int spanEnd = spannableString2.getSpanEnd(uRLSpan);
                                        String url = uRLSpan.getURL();
                                        spannableString2.removeSpan(uRLSpan);
                                        spannableString2.setSpan(new q19(this, url, url), spanStart, spanEnd, 33);
                                    }
                                } catch (Exception e3) {
                                    ug4.f(e3);
                                }
                                spannableStringBuilder4.append((CharSequence) spannableString2);
                            } else if (valueOf != null && (b2 = profileActivity.getMessagesController().b2(valueOf)) != null) {
                                int length = spannableStringBuilder4.length();
                                spannableStringBuilder4.append("</>");
                                spannableStringBuilder4.setSpan(new to2(R.drawable.managed_bot), length, spannableStringBuilder4.length(), 33);
                                spannableStringBuilder4.append(" ");
                                spannableStringBuilder4.append(nm.R2(fj6.Z(2131746240, faf.p(b2)), yle.Rc, profileActivity.D0, new zw8(this, valueOf, (byte) 20), false));
                            }
                            if (b26 != null || b27 != null) {
                                if (spannableStringBuilder4.length() > 0) {
                                    spannableStringBuilder4.append("\n\n");
                                }
                                if (b26 != null) {
                                    final long j4 = b26.id;
                                    spannableStringBuilder4.append(nm.R2(fj6.Z(2131746243, faf.r(b26)), yle.Rc, profileActivity.D0, new Runnable(this) { // from class: o19
                                        public final /* synthetic */ z19 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b4 = b3;
                                            long j5 = j4;
                                            z19 z19Var = this.b;
                                            switch (b4) {
                                                case 0:
                                                    z19Var.e.presentFragment(ProfileActivity.m3(j5));
                                                    break;
                                                default:
                                                    z19Var.e.presentFragment(ProfileActivity.m3(j5));
                                                    break;
                                            }
                                        }
                                    }, false));
                                }
                                if (b27 != null) {
                                    if (b26 != null) {
                                        spannableStringBuilder4.append("\n");
                                    }
                                    final long j5 = b27.id;
                                    final byte b4 = 1;
                                    spannableStringBuilder4.append(nm.R2(fj6.Z(2131746244, faf.r(b27)), yle.Rc, profileActivity.D0, new Runnable(this) { // from class: o19
                                        public final /* synthetic */ z19 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b42 = b4;
                                            long j52 = j5;
                                            z19 z19Var = this.b;
                                            switch (b42) {
                                                case 0:
                                                    z19Var.e.presentFragment(ProfileActivity.m3(j52));
                                                    break;
                                                default:
                                                    z19Var.e.presentFragment(ProfileActivity.m3(j52));
                                                    break;
                                            }
                                        }
                                    }, false));
                                }
                            }
                            fjeVar.setLinkTextRippleColor(Integer.valueOf(yle.q1(0.2f, profileActivity.getThemedColor(yle.v6))));
                            fjeVar.setText(spannableStringBuilder4);
                            break;
                        } else {
                            fjeVar.setFixedSize(14);
                            fjeVar.setText(null);
                            break;
                        }
                    } else if (i == profileActivity.X3) {
                        k2d b29 = profileActivity.getMessagesController().b2(Long.valueOf(profileActivity.h1));
                        if (b29 == null || !b29.bot || !b29.bot_can_edit) {
                            fjeVar.setFixedSize(0);
                            String r = faf.r(b29);
                            l2d l2dVar9 = profileActivity.z2;
                            fjeVar.setText(fj6.Z(2131746246, r, dc.R0((l2dVar9 == null || (ctcVar = l2dVar9.starref_program) == null) ? 0 : ctcVar.commission_permille)));
                            break;
                        } else {
                            fjeVar.setFixedSize(0);
                            String r2 = faf.r(b29);
                            l2d l2dVar10 = profileActivity.z2;
                            fjeVar.setText(fj6.Z(2131746245, r2, dc.R0((l2dVar10 == null || (ctcVar2 = l2dVar10.starref_program) == null) ? 0 : ctcVar2.commission_permille)));
                            break;
                        }
                    }
                } else {
                    fjeVar.setFixedSize(0);
                    fjeVar.setText(fj6.L0(2131754261));
                    break;
                }
                break;
            case 27:
                ac acVar = (ac) view;
                acVar.a(profileActivity.getThemedColor(yle.dk), R.drawable.filled_affiliate, fj6.L0(2131746247), null);
                l2d l2dVar11 = profileActivity.z2;
                if (l2dVar11 != null && (ctcVar3 = l2dVar11.starref_program) != null) {
                    str12 = dc.R0(ctcVar3.commission_permille);
                }
                acVar.setPercent(str12);
                break;
            case 32:
                TextView textView = (TextView) view;
                textView.setPadding(nm.M(16.0f), nm.M(10.0f), nm.M(16.0f), nm.M(10.0f));
                if (i == profileActivity.u4) {
                    SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder("⚠️");
                    to2 to2Var = new to2(R.drawable.round_warn);
                    to2Var.d(nm.M(1.0f));
                    to2Var.y = yle.u0(yle.fk, profileActivity.D0);
                    profileActivity.m7 = to2Var;
                    spannableStringBuilder5.setSpan(to2Var, 0, spannableStringBuilder5.length(), 33);
                    spannableStringBuilder5.append((CharSequence) " ");
                    spannableStringBuilder5.append((CharSequence) fj6.Z(2131746152, faf.l(profileActivity.getMessagesController().b2(Long.valueOf(profileActivity.h1)))));
                    textView.setText(spannableStringBuilder5);
                    break;
                }
                break;
            case 33:
                xp2 xp2Var = (xp2) view;
                if (profileActivity.I2 != null) {
                    i19 = ((e) profileActivity).currentAccount;
                    xp2Var.a(i19, profileActivity.getMessagesController().O0(Long.valueOf(profileActivity.I2.linked_community_id)));
                    break;
                } else if (profileActivity.h1 != 0 && (b22 = profileActivity.getMessagesController().b2(Long.valueOf(profileActivity.h1))) != null) {
                    i18 = ((e) profileActivity).currentAccount;
                    xp2Var.a(i18, profileActivity.getMessagesController().O0(Long.valueOf(b22.linked_community_id)));
                    break;
                }
                break;
            case 35:
                nc E0 = profileActivity.getMessagesController().E0();
                int i31 = i - profileActivity.q4;
                y7d y7dVar = E0.d;
                if (y7dVar != null && i31 >= 0 && i31 < y7dVar.keys.size()) {
                    String str19 = E0.d.keys.get(i31).provider;
                    ((dd) view).a(E0.d(str19), str19, true, TextUtils.equals(str19, E0.d.active_provider), false, true);
                    break;
                }
                break;
        }
    }

    @Override // gh9
    public final ci9 x(ViewGroup viewGroup, int i) {
        View bm5Var;
        View v19Var;
        View view;
        int i2;
        byte b = 0;
        Context context = this.c;
        ProfileActivity profileActivity = this.e;
        switch (i) {
            case 1:
                bm5Var = new bm5(this.c, yle.F6, 18, 7, false, profileActivity.D0);
                break;
            case 2:
            case 19:
            case ex7.S /* 30 */:
                s19 s19Var = new s19(18, profileActivity.D0, this.c, i == 30, i == 19);
                s19Var.setContentDescriptionValueFirst(true);
                bm5Var = s19Var;
                break;
            case 3:
                t19 t19Var = new t19(this, context, profileActivity, profileActivity.D0);
                profileActivity.x6 = t19Var;
                view = t19Var;
                bm5Var = view;
                break;
            case 4:
                view = new ya2(this, context, profileActivity.D0);
                bm5Var = view;
                break;
            case 5:
                View xs3Var = new xs3(context, profileActivity.D0);
                xs3Var.setPadding(nm.M(20.0f), nm.M(4.0f), 0, 0);
                bm5Var = xs3Var;
                break;
            case 6:
                bm5Var = new u19(18, 70, profileActivity.D0, context, false);
                break;
            case 7:
                bm5Var = new tma(context, (y69) null);
                break;
            case 8:
                bm5Var = new q9f(profileActivity.H4 == -1 ? 9 : 6, 0, profileActivity.D0, this.c, true, false);
                break;
            case 9:
            case 10:
            case 14:
            case 16:
            case 29:
            default:
                fje fjeVar = new fje(10, profileActivity.D0, context);
                fjeVar.getTextView().setGravity(1);
                ane.X(fjeVar.getTextView(), yle.u6, profileActivity.D0);
                fjeVar.getTextView().setMovementMethod(null);
                fjeVar.setText(nm.E0());
                fjeVar.getTextView().setPadding(0, nm.M(14.0f), 0, nm.M(14.0f));
                bm5Var = fjeVar;
                break;
            case 11:
            case 31:
                v19Var = new v19(context, nm.M(i == 31 ? 12.0f : 6.0f));
                v19Var.setTag(-33024);
                bm5Var = v19Var;
                break;
            case 12:
                v19Var = new w19(this, context);
                v19Var.setBackground(new ColorDrawable(0));
                v19Var.setTag(-33024);
                bm5Var = v19Var;
                break;
            case 13:
                if (profileActivity.R.getParent() != null) {
                    ((ViewGroup) profileActivity.R.getParent()).removeView(profileActivity.R);
                }
                View view2 = profileActivity.R;
                view2.setTag(-33024);
                bm5Var = view2;
                break;
            case 15:
                view = new y19(this, context, profileActivity.D0);
                bm5Var = view;
                break;
            case 17:
                bm5Var = new fje(context, profileActivity.D0);
                break;
            case 18:
            case 24:
                bm5Var = new k59(i == 18 ? (byte) 0 : (byte) 1, profileActivity.D0, context);
                break;
            case 20:
                bm5Var = new tie(18, profileActivity.D0, context, false);
                break;
            case 21:
                bm5Var = new y49(context, profileActivity.D0);
                break;
            case 22:
                bm5Var = new x19(context, profileActivity.D0);
                break;
            case 23:
                bm5Var = new p19(profileActivity);
                break;
            case 25:
                FrameLayout frameLayout = new FrameLayout(context);
                w61 w61Var = new w61(profileActivity.D0, context, true);
                w61Var.f();
                w61Var.i(fj6.M0(2131746239, null), false, true);
                w61Var.setOnClickListener(new m19(this, r6));
                frameLayout.addView(w61Var, euh.d(-1, 48.0f, ex7.D1, 18.0f, 14.0f, 18.0f, 14.0f));
                view = frameLayout;
                bm5Var = view;
                break;
            case 26:
                bm5Var = new fje(context, profileActivity.D0);
                break;
            case 27:
                bm5Var = new ac(context, profileActivity.D0);
                break;
            case 28:
                View h82Var = new h82(context, (byte) 22);
                h82Var.setTag(-33024);
                bm5Var = h82Var;
                break;
            case 32:
                bm5Var = new l29(profileActivity, context);
                break;
            case 33:
                bm5Var = new xp2(context, profileActivity.D0);
                break;
            case 34:
                FrameLayout frameLayout2 = new FrameLayout(context);
                w61 w61Var2 = new w61(profileActivity.D0, context, true);
                w61Var2.f();
                w61Var2.i(fj6.M0(2131754290, null), false, true);
                w61Var2.setOnClickListener(new m19(this, b));
                frameLayout2.addView(w61Var2, euh.d(-1, 48.0f, ex7.D1, 18.0f, 10.0f, 18.0f, 10.0f));
                view = frameLayout2;
                bm5Var = view;
                break;
            case 35:
                i2 = ((e) profileActivity).currentAccount;
                bm5Var = new dd(i2, profileActivity.D0, context);
                break;
        }
        if (i != 13) {
            bm5Var.setLayoutParams(new oh9(-1, -2));
        }
        return new mg9(bm5Var);
    }

    @Override // gh9
    public final void y(ci9 ci9Var) {
        View view = ci9Var.a;
        ProfileActivity profileActivity = this.e;
        if (view == profileActivity.R) {
            profileActivity.T = true;
        }
        if (view instanceof zie) {
            ((zie) view).a.setLoading(profileActivity.x5);
            ((zie) view).b.setLoading(profileActivity.x5);
        }
    }

    @Override // gh9
    public final void z(ci9 ci9Var) {
        View view = ci9Var.a;
        ProfileActivity profileActivity = this.e;
        if (view == profileActivity.R) {
            profileActivity.T = false;
        }
    }
}
