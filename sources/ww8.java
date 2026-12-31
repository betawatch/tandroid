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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.UserInfoActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ww8 extends qb9 {
    public final Context c;
    public final HashMap d = new HashMap();
    public final /* synthetic */ ProfileActivity e;

    public ww8(ProfileActivity profileActivity, Context context) {
        this.e = profileActivity;
        this.c = context;
    }

    @Override // vb9
    public final void A(rc9 rc9Var) {
        int b = rc9Var.b();
        ProfileActivity profileActivity = this.e;
        if (b == profileActivity.S2) {
            profileActivity.Q2 = null;
        }
    }

    @Override // qb9
    public final boolean D(rc9 rc9Var) {
        ProfileActivity profileActivity = this.e;
        if (profileActivity.j3 != -1) {
            int b = rc9Var.b();
            if (b != profileActivity.j3 && b != profileActivity.X2 && b != profileActivity.l3 && b != profileActivity.k3 && b != profileActivity.Z2 && b != profileActivity.a3 && b != profileActivity.D3 && b != profileActivity.m3 && b != profileActivity.n3 && b != profileActivity.u3 && b != profileActivity.r3 && b != profileActivity.o3 && b != profileActivity.q3 && b != profileActivity.v3 && b != profileActivity.w3 && b != profileActivity.z3 && b != profileActivity.A3 && b != profileActivity.B3 && b != profileActivity.C3 && b != profileActivity.S2 && b != profileActivity.g4 && b != profileActivity.i4 && b != profileActivity.m4 && b != profileActivity.l4 && b != profileActivity.p3 && b != profileActivity.Y2 && b != profileActivity.U2 && b != profileActivity.j4 && b != profileActivity.k4 && b != profileActivity.w4) {
                return false;
            }
        } else {
            View view = rc9Var.a;
            if (view instanceof whf) {
                Object currentObject = ((whf) view).getCurrentObject();
                if ((currentObject instanceof s8d) && iif.D((s8d) currentObject)) {
                    return false;
                }
            }
            int i = rc9Var.f;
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
                if (!((sad) arrayList2.get(i)).active || (str != null && str.equals(((sad) arrayList2.get(i)).username))) {
                    arrayList2.remove(i);
                    i--;
                }
                i++;
            }
            if (arrayList2.size() > 0) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    sad sadVar = (sad) arrayList2.get(i2);
                    SpannableString spannableString = new SpannableString(c50.i("@", sadVar.username));
                    HashMap hashMap = this.d;
                    ClickableSpan clickableSpan = (ClickableSpan) hashMap.get(sadVar);
                    if (clickableSpan == null) {
                        cm cmVar = new cm(this, sadVar, sadVar.username);
                        hashMap.put(sadVar, cmVar);
                        clickableSpan = cmVar;
                    }
                    spannableString.setSpan(clickableSpan, 0, spannableString.length(), 33);
                    spannableString.setSpan(new nq4(ave.Rc, this.e.D0), 0, spannableString.length(), 33);
                    spannableStringBuilder.append((CharSequence) spannableString);
                    if (i2 < arrayList2.size() - 1) {
                        spannableStringBuilder.append((CharSequence) ", ");
                    }
                }
                String M0 = rf6.M0(2131743081, null);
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

    @Override // vb9
    public final int b() {
        return this.e.R2;
    }

    @Override // vb9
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
    /* JADX WARN: Removed duplicated region for block: B:310:0x06a4  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x06b2  */
    /* JADX WARN: Removed duplicated region for block: B:731:0x106e  */
    /* JADX WARN: Removed duplicated region for block: B:734:0x1072  */
    /* JADX WARN: Removed duplicated region for block: B:763:0x110e  */
    /* JADX WARN: Removed duplicated region for block: B:766:0x1122  */
    /* JADX WARN: Removed duplicated region for block: B:784:0x114b  */
    /* JADX WARN: Removed duplicated region for block: B:807:0x117c  */
    /* JADX WARN: Removed duplicated region for block: B:808:0x1114  */
    @Override // vb9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(rc9 rc9Var, int i) {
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
        sad sadVar;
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
        wxc wxcVar;
        wxc wxcVar2;
        ymb ymbVar;
        s8d b2;
        wxc wxcVar3;
        s8d b22;
        int i18;
        int i19;
        ProfileActivity profileActivity = this.e;
        ArrayList arrayList = profileActivity.d5;
        HashSet hashSet = profileActivity.w5;
        int i20 = rc9Var.f;
        View view = rc9Var.a;
        String str10 = "";
        String str11 = null;
        r11 = null;
        String str12 = null;
        ksb ksbVar = null;
        final byte b3 = 0;
        switch (i20) {
            case 1:
                xi5 xi5Var = (xi5) view;
                if (i == profileActivity.H3) {
                    if (!gd2.T(profileActivity.I2) || profileActivity.I2.megagroup || profileActivity.O3 == -1) {
                        xi5Var.setText(rf6.L0(2131748839));
                    } else {
                        xi5Var.setText(rf6.L0(2131745757));
                    }
                } else if (i == profileActivity.E4) {
                    xi5Var.setText(rf6.L0(2131752308));
                } else if (i == profileActivity.i3) {
                    xi5Var.setText(rf6.L0(2131745512));
                } else if (i == profileActivity.W2) {
                    xi5Var.setText(rf6.L0(2131754705));
                } else if (i == profileActivity.t3) {
                    xi5Var.setText(rf6.L0(2131745002));
                } else if (i == profileActivity.y3) {
                    xi5Var.setText(rf6.L0(2131745009));
                } else if (i == profileActivity.y4) {
                    xi5Var.setText(rf6.L0(2131752951));
                }
                int themedColor = profileActivity.getThemedColor(ave.F6);
                RectF rectF = ProfileActivity.o7;
                xi5Var.setTextColor(themedColor);
                break;
            case 2:
            case 19:
            case ws7.S /* 30 */:
                bse bseVar = (bse) view;
                if (i == profileActivity.Y2) {
                    t8d c2 = profileActivity.getMessagesController().c2(profileActivity.h1);
                    if (c2 != null && c2.birthday != null) {
                        boolean e = gl0.e(c2);
                        elb elbVar = c2.birthday;
                        boolean z12 = (elbVar.flags & 1) != 0;
                        int years = z12 ? Period.between(LocalDate.of(elbVar.year, elbVar.month, elbVar.day), LocalDate.now()).getYears() : -1;
                        String k0 = UserInfoActivity.k0(c2.birthday);
                        bseVar.c(wx3.q(z12 ? rf6.G(years, e ? "ProfileBirthdayTodayValueYear" : "ProfileBirthdayValueYear", k0) : rf6.Z(e ? 2131746254 : 2131746251, k0), bseVar.a, new lw8(this, rc9Var, i, b3)), rf6.L0(e ? 2131746255 : 2131746257), (!profileActivity.t1 && profileActivity.S3 == -1 && profileActivity.T3 == -1) ? false : true);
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
                        s8d b23 = profileActivity.getMessagesController().b2(Long.valueOf(profileActivity.h1));
                        if (b23 != null) {
                            if (!TextUtils.isEmpty(profileActivity.r5)) {
                                L02 = loa.m(new StringBuilder("+"), profileActivity.r5, oc8.g());
                                str8 = profileActivity.r5;
                            } else if (!TextUtils.isEmpty(b23.phone)) {
                                String m = loa.m(new StringBuilder("+"), b23.phone, oc8.g());
                                str8 = b23.phone;
                                L02 = m;
                            }
                            boolean z13 = str8 == null && str8.matches("888\\d{8}");
                            profileActivity.p5 = z13;
                            bseVar.c(L02, rf6.L0(!z13 ? 2131754204 : 2131746823), false);
                        }
                        L02 = rf6.L0(2131746826);
                        str8 = null;
                        if (str8 == null) {
                        }
                        profileActivity.p5 = z13;
                        bseVar.c(L02, rf6.L0(!z13 ? 2131754204 : 2131746823), false);
                    } else if (i == profileActivity.L3) {
                        t8d c22 = profileActivity.getMessagesController().c2(profileActivity.h1);
                        if (c22 != null) {
                            TLRPC.TL_textWithEntities tL_textWithEntities = c22.note;
                            i4 = ((e) profileActivity).currentAccount;
                            if (zhf.h(i4).p()) {
                                i0 = z77.i0(tL_textWithEntities, false);
                                if (!(i0 instanceof SpannableStringBuilder)) {
                                    i0 = new SpannableStringBuilder(i0);
                                }
                                pm.c((SpannableStringBuilder) i0, 1, false, false);
                            } else {
                                i0 = z77.i0(z77.N5(tL_textWithEntities), false);
                            }
                            bseVar.d(i0, rf6.L0(2131746181), rf6.L0(2131746180));
                        }
                    } else if (i == profileActivity.P3) {
                        ArrayList arrayList2 = new ArrayList();
                        if (profileActivity.h1 != 0) {
                            s8d b24 = profileActivity.getMessagesController().b2(Long.valueOf(profileActivity.h1));
                            if (b24 != null) {
                                arrayList2.addAll(b24.usernames);
                                if (!TextUtils.isEmpty(b24.username)) {
                                    sadVar = nth.b(b24.username, arrayList2);
                                    str5 = b24.username;
                                    ArrayList arrayList3 = b24 != null ? new ArrayList() : new ArrayList(b24.usernames);
                                    if (TextUtils.isEmpty(str5)) {
                                        int i21 = 0;
                                        while (true) {
                                            if (i21 < arrayList3.size()) {
                                                sad sadVar2 = (sad) arrayList3.get(i21);
                                                if (sadVar2 == null || !sadVar2.active || TextUtils.isEmpty(sadVar2.username)) {
                                                    i21++;
                                                } else {
                                                    str5 = sadVar2.username;
                                                    sadVar = sadVar2;
                                                }
                                            }
                                        }
                                    }
                                    String L04 = rf6.L0(2131743087);
                                    if (str5 == null) {
                                        String concat = "@".concat(str5);
                                        if (sadVar == null || sadVar.editable) {
                                            str7 = concat;
                                        } else {
                                            SpannableString spannableString = new SpannableString(concat);
                                            HashMap hashMap = this.d;
                                            ClickableSpan clickableSpan = (ClickableSpan) hashMap.get(sadVar);
                                            if (clickableSpan == null) {
                                                cm cmVar = new cm(this, sadVar, sadVar.username);
                                                hashMap.put(sadVar, cmVar);
                                                clickableSpan = cmVar;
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
                            sadVar = null;
                            str5 = null;
                            if (b24 != null) {
                            }
                            if (TextUtils.isEmpty(str5)) {
                            }
                            String L042 = rf6.L0(2131743087);
                            if (str5 == null) {
                            }
                            z = !profileActivity.v1;
                            ArrayList arrayList42 = arrayList3;
                            str3 = str7;
                            arrayList2 = arrayList42;
                            str4 = L042;
                        } else if (profileActivity.I2 != null) {
                            iqb O0 = profileActivity.getMessagesController().O0(Long.valueOf(profileActivity.i1));
                            String K = gd2.K(false, O0);
                            if (O0 != null) {
                                arrayList2.addAll(O0.usernames);
                            }
                            if (gd2.t0(O0)) {
                                z2 = !profileActivity.v1;
                                StringBuilder sb = new StringBuilder();
                                qp8.A(profileActivity.getMessagesController().S2, "/", K, sb);
                                String str13 = str10;
                                if (profileActivity.j1 != 0) {
                                    str13 = "/" + profileActivity.j1;
                                }
                                sb.append(str13);
                                str6 = sb.toString();
                                str4 = rf6.L0(2131748791);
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
                                str4 = rf6.L0(2131748787);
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
                        bseVar.c(str3, E(str5, arrayList2, str4), profileActivity.J3 == -1 && !(!profileActivity.t1 && profileActivity.S3 == -1 && profileActivity.T3 == -1) && profileActivity.Y2 < 0);
                    } else if (i == profileActivity.M3) {
                        lqb lqbVar = profileActivity.y2;
                        if (lqbVar != null) {
                            xpb xpbVar = lqbVar.location;
                            if (xpbVar instanceof ypb) {
                                bseVar.c(((ypb) xpbVar).address, rf6.L0(2131753914), false);
                            }
                        }
                    } else if (i == profileActivity.X2) {
                        i3 = ((e) profileActivity).currentAccount;
                        s8d f = zhf.h(i3).f();
                        bseVar.c((f == null || (str2 = f.phone) == null || str2.length() == 0) ? rf6.L0(2131747364) : loa.m(new StringBuilder("+"), f.phone, oc8.g()), rf6.L0(2131743673), true);
                        bseVar.setContentDescriptionValueFirst(false);
                    } else if (i == profileActivity.Z2) {
                        i2 = ((e) profileActivity).currentAccount;
                        s8d f2 = zhf.h(i2).f();
                        String L05 = rf6.L0(2131743087);
                        if (f2 == null || f2.usernames.size() <= 0) {
                            String p = iif.p(f2);
                            if (f2 == null || TextUtils.isEmpty(p)) {
                                L0 = rf6.L0(2131743074);
                                charSequence = L05;
                            } else {
                                L0 = c50.i("@", p);
                                charSequence = L05;
                            }
                        } else {
                            int i22 = 0;
                            while (true) {
                                if (i22 < f2.usernames.size()) {
                                    sad sadVar3 = f2.usernames.get(i22);
                                    if (sadVar3 == null || !sadVar3.active || TextUtils.isEmpty(sadVar3.username)) {
                                        i22++;
                                    } else {
                                        str = sadVar3.username;
                                    }
                                } else {
                                    str = null;
                                }
                            }
                            if (str == null) {
                                str = f2.username;
                            }
                            L0 = (str == null || TextUtils.isEmpty(str)) ? rf6.L0(2131743074) : "@".concat(str);
                            charSequence = E(str, f2.usernames, L05);
                        }
                        bseVar.c(L0, charSequence, true);
                        bseVar.setContentDescriptionValueFirst(true);
                    }
                    z = false;
                }
                if (b3 != 0) {
                    Drawable drawable = bseVar.getContext().getDrawable(R.drawable.msg_input_gift);
                    int themedColor2 = profileActivity.getThemedColor(ave.P6);
                    RectF rectF2 = ProfileActivity.o7;
                    drawable.setColorFilter(new PorterDuffColorFilter(themedColor2, PorterDuff.Mode.MULTIPLY));
                    profileActivity.j7 = drawable;
                    if (iif.c(profileActivity.z2)) {
                        bseVar.setImage(null);
                        bseVar.setImageClickListener(null);
                    } else {
                        bseVar.b(drawable, rf6.L0(2131749369));
                        bseVar.setImageClickListener(new ju8(profileActivity, (byte) 12));
                    }
                } else if (z) {
                    Drawable drawable2 = bseVar.getContext().getDrawable(R.drawable.header_qr_24);
                    int themedColor3 = profileActivity.getThemedColor(ave.p8);
                    RectF rectF3 = ProfileActivity.o7;
                    drawable2.setColorFilter(new PorterDuffColorFilter(themedColor3, PorterDuff.Mode.MULTIPLY));
                    profileActivity.k7 = drawable2;
                    bseVar.b(drawable2, rf6.L0(2131750352));
                    bseVar.setImageClickListener(new ju8(profileActivity, (byte) 12));
                } else {
                    bseVar.setImage(null);
                    bseVar.setImageClickListener(null);
                }
                bseVar.setTag(Integer.valueOf(i));
                bseVar.a.setLoading(profileActivity.x5);
                bseVar.b.setLoading(profileActivity.x5);
                break;
            case 3:
                s1 s1Var = (s1) view;
                if (i == profileActivity.N3) {
                    s8d s8dVar = profileActivity.z2.user;
                    if (s8dVar == null) {
                        s8dVar = profileActivity.getMessagesController().b2(Long.valueOf(profileActivity.z2.id));
                    }
                    s1Var.f(profileActivity.z2.about, rf6.L0(2131743178), profileActivity.v2 || !(s8dVar == null || !s8dVar.premium || profileActivity.z2.about == null));
                    break;
                } else if (i == profileActivity.O3) {
                    String str15 = profileActivity.y2.about;
                    while (str15.contains("\n\n\n")) {
                        str15 = str15.replace("\n\n\n", "\n\n");
                    }
                    s1Var.f(str15, rf6.L0(2131751382), gd2.T(profileActivity.I2) && !profileActivity.I2.megagroup);
                    break;
                } else if (i == profileActivity.a3) {
                    t8d t8dVar = profileActivity.z2;
                    if (t8dVar == null || !TextUtils.isEmpty(t8dVar.about)) {
                        t8d t8dVar2 = profileActivity.z2;
                        s1Var.f(t8dVar2 == null ? rf6.L0(2131748415) : t8dVar2.about, rf6.L0(2131743178), profileActivity.getUserConfig().p());
                        t8d t8dVar3 = profileActivity.z2;
                        profileActivity.D2 = t8dVar3 != null ? t8dVar3.about : null;
                    } else {
                        s1Var.f(rf6.L0(2131743178), rf6.L0(2131743177), false);
                        profileActivity.D2 = null;
                    }
                    s1Var.setMoreButtonDisabled(true);
                    break;
                }
                break;
            case 4:
            case 18:
            case 24:
                rre rreVar = (rre) view;
                int i23 = ave.g6;
                int i24 = ave.A6;
                rreVar.g(i23, i24);
                rreVar.setTag(Integer.valueOf(i24));
                if (i == profileActivity.B4) {
                    int i25 = profileActivity.getMessagesController().c1(Integer.valueOf(nth.h(profileActivity.l1))).ttl;
                    rreVar.q(rf6.L0(2131748193), i25 == 0 ? rf6.L0(2131744884) : rf6.c0(i25), false, false);
                } else if (i == profileActivity.W4) {
                    rreVar.k(rf6.L0(2131743324), false);
                    rreVar.g(-1, ave.j7);
                } else if (i == profileActivity.C4) {
                    jp5 jp5Var = new jp5();
                    TLRPC.EncryptedChat c1 = profileActivity.getMessagesController().c1(Integer.valueOf(nth.h(profileActivity.l1)));
                    byte[] bArr = c1.key_hash;
                    jp5Var.a = bArr;
                    if (bArr == null) {
                        byte[] bArr2 = c1.auth_key;
                        Typeface typeface = pm.a;
                        byte[] bArr3 = new byte[16];
                        System.arraycopy(Utilities.n(bArr2), 0, bArr3, 0, 16);
                        jp5Var.a = bArr3;
                        c1.key_hash = bArr3;
                    }
                    jp5Var.invalidateSelf();
                    rreVar.v(rf6.L0(2131751055), jp5Var, false);
                    rreVar.setValueImageAlignedToValue(true);
                } else if (i == profileActivity.X4) {
                    rreVar.g(-1, ave.i6);
                    if (profileActivity.I2.megagroup) {
                        rreVar.k(rf6.L0(2131746192), false);
                    } else {
                        rreVar.k(rf6.L0(2131746193), false);
                    }
                } else if (i == profileActivity.I4) {
                    lqb lqbVar2 = profileActivity.y2;
                    iqb iqbVar = profileActivity.I2;
                    if (lqbVar2 != null) {
                        if (!gd2.T(iqbVar) || profileActivity.I2.megagroup) {
                            rreVar.s(rf6.L0(2131752308), rf6.E(profileActivity.y2.participants_count, ','), R.drawable.msg_groups, i != profileActivity.S4 + (-1));
                        } else {
                            rreVar.s(rf6.L0(2131752214), rf6.E(profileActivity.y2.participants_count, ','), R.drawable.msg_groups, i != profileActivity.S4 + (-1));
                        }
                    } else if (!gd2.T(iqbVar) || profileActivity.I2.megagroup) {
                        rreVar.o(R.drawable.msg_groups, rf6.L0(2131752308), i != profileActivity.S4 + (-1));
                    } else {
                        rreVar.o(R.drawable.msg_groups, rf6.L0(2131752214), i != profileActivity.S4 + (-1));
                    }
                } else if (i == profileActivity.J4) {
                    if (profileActivity.y2 != null) {
                        rreVar.s(rf6.L0(2131743849), String.format("%d", Integer.valueOf(profileActivity.y2.requests_pending)), R.drawable.msg_requests, i != profileActivity.S4 - 1);
                    }
                } else if (i == profileActivity.K4) {
                    if (profileActivity.y2 != null) {
                        rreVar.s(rf6.L0(2131752454), String.format("%d", Integer.valueOf(profileActivity.y2.admins_count)), R.drawable.msg_admins, i != profileActivity.S4 - 1);
                    } else {
                        rreVar.o(R.drawable.msg_admins, rf6.L0(2131752454), i != profileActivity.S4 - 1);
                    }
                } else if (i == profileActivity.L4) {
                    rreVar.o(R.drawable.msg_customize, rf6.L0(2131752456), i != profileActivity.S4 - 1);
                } else if (i == profileActivity.O4) {
                    i15 = ((e) profileActivity).currentAccount;
                    xxc c = qu0.g(i15).c(-profileActivity.i1);
                    i16 = ((e) profileActivity).currentAccount;
                    long i26 = qu0.g(i16).i(-profileActivity.i1);
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    if (i26 > 0) {
                        double d = i26 / 1.0E9d;
                        if (d > 1000.0d) {
                            spannableStringBuilder.append((CharSequence) "TON ").append((CharSequence) pm.p0((int) d, 0));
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
                        spannableStringBuilder.append((CharSequence) "XTR ").append((CharSequence) n2b.Q0(c, 0.777f, ' '));
                    }
                    rreVar.s(rf6.L0(2131752215), gk1.L(n2b.j1(false, spannableStringBuilder, 0.7f, null), rreVar.getTextView().getPaint(), 1.0f, 0.0f, true), R.drawable.menu_feature_paid, true);
                } else if (i == profileActivity.s4) {
                    rreVar.g(ave.p6, ave.o6);
                    rreVar.o(R.drawable.ai_model_add, rf6.L0(2131754291), false);
                    rreVar.y = 17;
                    rreVar.s = 61;
                } else if (i == profileActivity.M4) {
                    i14 = ((e) profileActivity).currentAccount;
                    xxc c3 = qu0.g(i14).c(profileActivity.h1);
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                    if (c3.amount > 0) {
                        spannableStringBuilder2.append((CharSequence) "XTR ").append((CharSequence) n2b.Q0(c3, 0.777f, ' '));
                    }
                    rreVar.s(rf6.L0(2131753066), gk1.L(n2b.j1(false, spannableStringBuilder2, 0.7f, null), rreVar.getTextView().getPaint(), 1.0f, 0.0f, true), R.drawable.menu_premium_main, true);
                } else if (i == profileActivity.N4) {
                    i13 = ((e) profileActivity).currentAccount;
                    long i27 = qu0.g(i13).i(profileActivity.h1);
                    SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
                    if (i27 > 0) {
                        double d2 = i27 / 1.0E9d;
                        if (d2 > 1000.0d) {
                            spannableStringBuilder3.append((CharSequence) "TON ").append((CharSequence) pm.p0((int) d2, 0));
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
                    rreVar.s(rf6.L0(2131753065), gk1.L(n2b.j1(false, spannableStringBuilder3, 0.7f, null), rreVar.getTextView().getPaint(), 1.0f, 0.0f, true), R.drawable.outline_gram_24, true);
                } else if (i == profileActivity.R4) {
                    if (profileActivity.y2 != null) {
                        String L06 = rf6.L0(2131752389);
                        lqb lqbVar3 = profileActivity.y2;
                        rreVar.s(L06, String.format("%d", Integer.valueOf(Math.max(lqbVar3.banned_count, lqbVar3.kicked_count))), R.drawable.msg_user_remove, i != profileActivity.S4 - 1);
                    } else {
                        rreVar.o(R.drawable.msg_user_remove, rf6.L0(2131752389), i != profileActivity.S4 - 1);
                    }
                } else if (i == profileActivity.H4) {
                    rreVar.g(i23, i24);
                    int i28 = i + 1;
                    rreVar.o(R.drawable.msg_contact_add, rf6.L0(2131754394), profileActivity.S4 == -1 || (i28 >= profileActivity.F4 && i28 < profileActivity.G4));
                } else if (i == profileActivity.Y3) {
                    rreVar.k(rf6.L0(2131745122), true);
                } else if (i == profileActivity.d4) {
                    rreVar.o(R.drawable.msg_contact_add, rf6.L0(2131754370), false);
                    rreVar.g(i23, i24);
                } else if (i == profileActivity.a4) {
                    rreVar.o(R.drawable.menu_reaction_delete_24, rf6.L0(2131751430), false);
                    rreVar.g(ave.k7, ave.j7);
                } else if (i == profileActivity.b4) {
                    iqb O02 = profileActivity.getMessagesController().O0(Long.valueOf(-profileActivity.o5));
                    if (O02 == null || !gd2.w(2, O02)) {
                        rreVar.o(R.drawable.msg_report, rf6.L0(2131745740), false);
                    } else {
                        rreVar.o(R.drawable.msg_block2, rf6.L0(2131745739), false);
                    }
                    rreVar.g(ave.k7, ave.j7);
                } else if (i == profileActivity.Z3) {
                    rreVar.k(rf6.L0(2131745715), false);
                    int i29 = ave.j7;
                    rreVar.g(-1, i29);
                    rreVar.g(-1, i29);
                } else if (i == profileActivity.k3) {
                    rreVar.u(rf6.L0(2131748696), rf6.j0(), false, R.drawable.msg2_language, false);
                    rreVar.setImageLeft(23);
                } else if (i == profileActivity.j3) {
                    rreVar.o(R.drawable.msg2_notifications, rf6.L0(2131747454), true);
                } else if (i == profileActivity.l3) {
                    rreVar.o(R.drawable.msg2_secret, rf6.L0(2131746304), true);
                } else if (i == profileActivity.m3) {
                    rreVar.o(R.drawable.msg2_data, rf6.L0(2131751600), true);
                } else if (i == profileActivity.n3) {
                    rreVar.o(R.drawable.msg2_discussion, rf6.L0(2131752134), true);
                } else if (i == profileActivity.o3) {
                    rreVar.o(R.drawable.msg2_folder, rf6.L0(2131750614), true);
                } else if (i == profileActivity.q3) {
                    rreVar.o(R.drawable.msg2_sticker, rf6.L0(2131744275), true);
                } else if (i == profileActivity.p3) {
                    rreVar.o(R.drawable.msg2_battery, rf6.L0(2131746599), true);
                } else if (i == profileActivity.u3) {
                    rreVar.o(R.drawable.msg2_ask_question, rf6.L0(2131753939), true);
                } else if (i == profileActivity.v3) {
                    rreVar.o(R.drawable.msg2_help, rf6.L0(2131743655), true);
                } else if (i == profileActivity.w3) {
                    rreVar.o(R.drawable.msg2_policy, rf6.L0(2131746316), false);
                } else if (i == profileActivity.z3) {
                    rreVar.k(rf6.L0(2131751536), true);
                } else if (i == profileActivity.A3) {
                    rreVar.k(rf6.L0(2131751537), true);
                } else if (i == profileActivity.B3) {
                    rreVar.k(rf6.L0(2131751573), profileActivity.C3 != -1);
                } else if (i == profileActivity.C3) {
                    rreVar.k("Switch Backend", false);
                } else if (i == profileActivity.r3) {
                    rreVar.o(R.drawable.msg2_devices, rf6.L0(2131751378), true);
                } else if (i == profileActivity.S2) {
                    profileActivity.Z.L(86);
                    profileActivity.Z.H();
                    rreVar.p(rf6.L0(2131745039), profileActivity.Z, false);
                    rreVar.g(ave.p6, ave.o6);
                    rreVar.getImageView().setPadding(0, 0, 0, pm.M(8.0f));
                    rreVar.setImageLeft(12);
                    profileActivity.Q2 = rreVar;
                } else if (i == profileActivity.e4) {
                    rreVar.o(R.drawable.msg_contact_add, rf6.L0(2131753006), false);
                    rreVar.g(ave.p6, ave.o6);
                } else if (i == profileActivity.g4) {
                    rreVar.o(R.drawable.msg_groups_create, rf6.L0(2131754365), false);
                } else if (i == profileActivity.i4) {
                    rreVar.p(rf6.L0(2131743644), new dn(pm.M(24.0f), pm.M(24.0f), kq8.d().f), true);
                    rreVar.setImageLeft(23);
                } else if (i == profileActivity.j4) {
                    i12 = ((e) profileActivity).currentAccount;
                    l0b t = l0b.t(i12);
                    long j = t.m().amount;
                    String L07 = rf6.L0(2131748210);
                    CharSequence charSequence2 = str10;
                    if (t.e) {
                        charSequence2 = str10;
                        if (j > 0) {
                            charSequence2 = n2b.P0(t.m(), 0.85f, ' ');
                        }
                    }
                    rreVar.t(L07, charSequence2, new dn(pm.M(24.0f), pm.M(24.0f), kq8.d().h), true);
                    rreVar.setImageLeft(23);
                } else if (i == profileActivity.k4) {
                    i11 = ((e) profileActivity).currentAccount;
                    l0b I = l0b.I(i11);
                    long j2 = I.m().amount;
                    String L08 = rf6.L0(2131747901);
                    CharSequence charSequence3 = str10;
                    if (I.e) {
                        charSequence3 = str10;
                        if (j2 > 0) {
                            charSequence3 = n2b.P0(I.m(), 0.85f, ' ');
                        }
                    }
                    rreVar.s(L08, charSequence3, R.drawable.settings_gram_24, true);
                    rreVar.setImageLeft(23);
                } else if (i == profileActivity.l4) {
                    rreVar.o(R.drawable.menu_shop, rf6.L0(2131743665), true);
                    rreVar.setImageLeft(23);
                } else if (i == profileActivity.m4) {
                    rreVar.o(R.drawable.menu_gift, rf6.L0(2131745162), false);
                    rreVar.setImageLeft(23);
                } else {
                    i5 = profileActivity.botPermissionLocation;
                    if (i == i5) {
                        String L09 = rf6.L0(2131752952);
                        gs0 gs0Var = profileActivity.w2;
                        boolean z14 = gs0Var != null && gs0Var.f();
                        int themedColor4 = profileActivity.getThemedColor(ave.dk);
                        i10 = profileActivity.botPermissionBiometry;
                        rreVar.m(L09, z14, R.drawable.filled_access_location, themedColor4, i10 != -1);
                    } else {
                        i6 = profileActivity.botPermissionBiometry;
                        if (i == i6) {
                            String L010 = rf6.L0(2131752954);
                            iq0 iq0Var = profileActivity.x2;
                            rreVar.m(L010, iq0Var != null && iq0Var.e, R.drawable.filled_access_fingerprint, profileActivity.getThemedColor(ave.gk), false);
                        } else {
                            i7 = profileActivity.botPermissionEmojiStatus;
                            if (i == i7) {
                                String L011 = rf6.L0(2131752953);
                                t8d t8dVar4 = profileActivity.z2;
                                boolean z15 = t8dVar4 != null && t8dVar4.bot_can_manage_emoji_status;
                                int themedColor5 = profileActivity.getThemedColor(ave.bk);
                                i8 = profileActivity.botPermissionLocation;
                                if (i8 == -1) {
                                    i9 = profileActivity.botPermissionBiometry;
                                    if (i9 == -1) {
                                        z3 = false;
                                        rreVar.m(L011, z15, R.drawable.filled_access_sleeping, themedColor5, z3);
                                    }
                                }
                                z3 = true;
                                rreVar.m(L011, z15, R.drawable.filled_access_sleeping, themedColor5, z3);
                            }
                        }
                    }
                }
                bwe.U(rreVar.c, ave.C6, profileActivity.D0);
                break;
            case 6:
                iu7 iu7Var = (iu7) view;
                if (i == profileActivity.R3) {
                    i17 = ((e) profileActivity).currentAccount;
                    SharedPreferences A1 = gg7.A1(i17);
                    long j3 = profileActivity.l1;
                    if (j3 == 0) {
                        j3 = profileActivity.h1;
                        if (j3 == 0) {
                            j3 = -profileActivity.i1;
                        }
                    }
                    String r = vu7.r(j3, profileActivity.j1, false);
                    boolean z16 = A1.getBoolean("custom_" + r, false);
                    boolean contains = A1.contains("notify2_" + r);
                    int i30 = zo6.i("notify2_", r, A1, 0);
                    int i31 = zo6.i("notifyuntil_", r, A1, 0);
                    if (i30 == 3 && i31 != Integer.MAX_VALUE) {
                        int currentTime = i31 - profileActivity.getConnectionsManager().getCurrentTime();
                        if (currentTime <= 0) {
                            str11 = z16 ? rf6.L0(2131747450) : rf6.L0(2131747424);
                            z5 = true;
                        } else {
                            if (currentTime < 3600) {
                                str11 = rf6.Y(2131742174, "WillUnmuteIn", rf6.G(currentTime / 60, "Minutes", new Object[0]));
                            } else if (currentTime < 86400) {
                                str11 = rf6.Y(2131742174, "WillUnmuteIn", rf6.G((int) Math.ceil((currentTime / 60.0f) / 60.0f), "Hours", new Object[0]));
                            } else if (currentTime < 31536000) {
                                str11 = rf6.Y(2131742174, "WillUnmuteIn", rf6.G((int) Math.ceil(((currentTime / 60.0f) / 60.0f) / 24.0f), "Days", new Object[0]));
                            }
                            z5 = false;
                        }
                    } else if (i30 == 0) {
                        if (!contains) {
                            z4 = profileActivity.getNotificationsController().z(j3);
                            if (z4) {
                                L03 = rf6.L0(2131747426);
                            } else if (z16) {
                                str11 = rf6.L0(2131747450);
                                z5 = z4;
                            } else {
                                L03 = rf6.L0(2131747424);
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
                        if (i30 != 1) {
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
                        str11 = rf6.L0(2131747426);
                    }
                    if (hashSet != null && !hashSet.isEmpty()) {
                        str11 = String.format(Locale.US, rf6.J0(hashSet.size(), "NotificationTopicExceptionsDesctription"), str11, Integer.valueOf(hashSet.size()));
                    }
                    String str16 = str11;
                    iu7Var.setAnimationsEnabled(profileActivity.A5);
                    iu7Var.b(rf6.L0(2131747456), str16, 0, z5, 0, false, profileActivity.o4 >= 0, false);
                    break;
                }
                break;
            case 7:
                view.setTag(Integer.valueOf(i));
                break;
            case 8:
                whf whfVar = (whf) view;
                try {
                    boolean isEmpty = arrayList.isEmpty();
                    ArrayList arrayList5 = profileActivity.c5;
                    ksbVar = !isEmpty ? (ksb) arrayList5.get(((Integer) arrayList.get(i - profileActivity.F4)).intValue()) : (ksb) arrayList5.get(i - profileActivity.F4);
                } catch (Exception e2) {
                    qe4.f(e2);
                }
                if (ksbVar != null) {
                    if (ksbVar instanceof TLRPC.TL_chatChannelParticipant) {
                        TLRPC.ChannelParticipant channelParticipant = ((TLRPC.TL_chatChannelParticipant) ksbVar).channelParticipant;
                        String str17 = channelParticipant.rank;
                        if (channelParticipant instanceof TLRPC.TL_channelParticipantCreator) {
                            if (TextUtils.isEmpty(str17)) {
                                str17 = rf6.L0(2131752356);
                            }
                            z9 = false;
                            z10 = true;
                            z11 = true;
                        } else if (channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) {
                            if (TextUtils.isEmpty(str17)) {
                                str17 = rf6.L0(2131752457);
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
                        String str18 = ksbVar.rank;
                        if (ksbVar instanceof osb) {
                            if (TextUtils.isEmpty(str18)) {
                                str18 = rf6.L0(2131752356);
                            }
                            str9 = str18;
                            z6 = false;
                            z7 = true;
                            z8 = true;
                        } else if (ksbVar instanceof msb) {
                            if (TextUtils.isEmpty(str18)) {
                                str18 = rf6.L0(2131752457);
                            }
                            z6 = ksbVar.inviter_id == profileActivity.getUserConfig().e();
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
                    s8d b25 = profileActivity.getMessagesController().b2(Long.valueOf(ksbVar.user_id));
                    whfVar.a(str9, z7, z8, iif.D(b25) && gd2.h(profileActivity.getMessagesController().O0(Long.valueOf(profileActivity.i1))), new iw5(this, b25, str9, z7, z8, z6, (byte) 1));
                    whfVar.d(b25, i != profileActivity.G4 + (-1));
                    break;
                }
                break;
            case 12:
                view.requestLayout();
                break;
            case 15:
                wfa wfaVar = (wfa) view;
                if (i == profileActivity.g3) {
                    wfaVar.setType(1);
                    break;
                } else if (i == profileActivity.e3) {
                    wfaVar.setType(0);
                    break;
                } else if (i == profileActivity.c3) {
                    wfaVar.setType(2);
                    break;
                }
                break;
            case 17:
                ((hse) view).setText(rf6.L0(2131753109));
                break;
            case 20:
                ((vre) view).f(rf6.L0(2131747456), !profileActivity.getMessagesController().s2(profileActivity.a(), profileActivity.j1), false);
                break;
            case 21:
                sz8 sz8Var = (sz8) view;
                t8d t8dVar5 = profileActivity.z2;
                sz8Var.a(t8dVar5 != null ? t8dVar5.business_location : null, profileActivity.Q3 < 0 && !profileActivity.v1);
                break;
            case 22:
                nz8 nz8Var = (nz8) view;
                nz8Var.setOnTimezoneSwitchClick(new kw8(this, (byte) 2));
                t8d t8dVar6 = profileActivity.z2;
                nz8Var.a(t8dVar6 != null ? t8dVar6.business_work_hours : null, profileActivity.Z4, profileActivity.a5, (profileActivity.Q3 < 0 && !profileActivity.v1) || profileActivity.T3 >= 0);
                break;
            case 23:
                nw8 nw8Var = (nw8) view;
                iqb O03 = profileActivity.getMessagesController().O0(Long.valueOf(profileActivity.z2.personal_channel_id));
                ux8 ux8Var = profileActivity.A2;
                nw8Var.a(O03, ux8Var != null ? ux8Var.d : null);
                break;
            case 26:
                hse hseVar = (hse) view;
                hseVar.setLinkTextRippleColor(null);
                int i32 = profileActivity.V3;
                if (i != i32 || profileActivity.p4 < 0) {
                    if (i == profileActivity.t4) {
                        hseVar.setFixedSize(0);
                        hseVar.setText(rf6.L0(2131754260));
                        break;
                    } else if (i == i32) {
                        profileActivity.getMessagesController().f2(profileActivity.a());
                        t8d t8dVar7 = profileActivity.z2;
                        if (t8dVar7 != null) {
                            ymbVar = t8dVar7.bot_verification;
                        } else {
                            lqb lqbVar4 = profileActivity.y2;
                            ymbVar = lqbVar4 != null ? lqbVar4.bot_verification : null;
                        }
                        Long valueOf = (t8dVar7 == null || !TLObject.hasFlag(t8dVar7.flags2, 33554432)) ? null : Long.valueOf(profileActivity.z2.bot_manager_id);
                        t8d t8dVar8 = profileActivity.z2;
                        nnc nncVar = t8dVar8 != null ? t8dVar8.settings : null;
                        s8d b26 = (nncVar == null || nncVar.bot_inviter_id == 0) ? null : profileActivity.getMessagesController().b2(Long.valueOf(nncVar.bot_inviter_id));
                        s8d b27 = (nncVar == null || nncVar.bot_owner_id == 0) ? null : profileActivity.getMessagesController().b2(Long.valueOf(nncVar.bot_owner_id));
                        if (profileActivity.o4 >= 0 || ymbVar != null || valueOf != null || b26 != null || b27 != null) {
                            hseVar.setFixedSize(0);
                            s8d b28 = profileActivity.getMessagesController().b2(Long.valueOf(profileActivity.h1));
                            boolean z17 = b28 != null && b28.bot && b28.bot_can_edit;
                            SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder();
                            if (profileActivity.o4 >= 0) {
                                spannableStringBuilder4.append(pm.U2(rf6.L0(z17 ? 2131746236 : 2131746238), new xw7((Object) this, z17, (byte) 6)));
                                if (ymbVar != null || valueOf != null) {
                                    spannableStringBuilder4.append("\n\n\n");
                                }
                            }
                            if (ymbVar != null) {
                                spannableStringBuilder4.append("x");
                                spannableStringBuilder4.setSpan(new pn(ymbVar.icon, hseVar.getTextView().getPaint().getFontMetricsInt()), spannableStringBuilder4.length() - 1, spannableStringBuilder4.length(), 33);
                                spannableStringBuilder4.append(" ");
                                SpannableString spannableString2 = new SpannableString(z77.i0(ymbVar.description, false));
                                try {
                                    pm.c(spannableString2, 1, false, false);
                                    for (URLSpan uRLSpan : (URLSpan[]) spannableString2.getSpans(0, spannableString2.length(), URLSpan.class)) {
                                        int spanStart = spannableString2.getSpanStart(uRLSpan);
                                        int spanEnd = spannableString2.getSpanEnd(uRLSpan);
                                        String url = uRLSpan.getURL();
                                        spannableString2.removeSpan(uRLSpan);
                                        spannableString2.setSpan(new ow8(this, url, url), spanStart, spanEnd, 33);
                                    }
                                } catch (Exception e3) {
                                    qe4.f(e3);
                                }
                                spannableStringBuilder4.append((CharSequence) spannableString2);
                            } else if (valueOf != null && (b2 = profileActivity.getMessagesController().b2(valueOf)) != null) {
                                int length = spannableStringBuilder4.length();
                                spannableStringBuilder4.append("</>");
                                spannableStringBuilder4.setSpan(new fn2(R.drawable.managed_bot), length, spannableStringBuilder4.length(), 33);
                                spannableStringBuilder4.append(" ");
                                spannableStringBuilder4.append(pm.R2(rf6.Z(2131746240, iif.p(b2)), ave.Rc, profileActivity.D0, new as8(this, valueOf, (byte) 20), false));
                            }
                            if (b26 != null || b27 != null) {
                                if (spannableStringBuilder4.length() > 0) {
                                    spannableStringBuilder4.append("\n\n");
                                }
                                if (b26 != null) {
                                    final long j4 = b26.id;
                                    spannableStringBuilder4.append(pm.R2(rf6.Z(2131746243, iif.r(b26)), ave.Rc, profileActivity.D0, new Runnable(this) { // from class: mw8
                                        public final /* synthetic */ ww8 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b4 = b3;
                                            long j5 = j4;
                                            ww8 ww8Var = this.b;
                                            switch (b4) {
                                                case 0:
                                                    ww8Var.e.presentFragment(ProfileActivity.m3(j5));
                                                    break;
                                                default:
                                                    ww8Var.e.presentFragment(ProfileActivity.m3(j5));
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
                                    spannableStringBuilder4.append(pm.R2(rf6.Z(2131746244, iif.r(b27)), ave.Rc, profileActivity.D0, new Runnable(this) { // from class: mw8
                                        public final /* synthetic */ ww8 b;

                                        {
                                            this.b = this;
                                        }

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b42 = b4;
                                            long j52 = j5;
                                            ww8 ww8Var = this.b;
                                            switch (b42) {
                                                case 0:
                                                    ww8Var.e.presentFragment(ProfileActivity.m3(j52));
                                                    break;
                                                default:
                                                    ww8Var.e.presentFragment(ProfileActivity.m3(j52));
                                                    break;
                                            }
                                        }
                                    }, false));
                                }
                            }
                            hseVar.setLinkTextRippleColor(Integer.valueOf(ave.q1(0.2f, profileActivity.getThemedColor(ave.v6))));
                            hseVar.setText(spannableStringBuilder4);
                            break;
                        } else {
                            hseVar.setFixedSize(14);
                            hseVar.setText(null);
                            break;
                        }
                    } else if (i == profileActivity.X3) {
                        s8d b29 = profileActivity.getMessagesController().b2(Long.valueOf(profileActivity.h1));
                        if (b29 == null || !b29.bot || !b29.bot_can_edit) {
                            hseVar.setFixedSize(0);
                            String r2 = iif.r(b29);
                            t8d t8dVar9 = profileActivity.z2;
                            hseVar.setText(rf6.Z(2131746246, r2, fc.R0((t8dVar9 == null || (wxcVar = t8dVar9.starref_program) == null) ? 0 : wxcVar.commission_permille)));
                            break;
                        } else {
                            hseVar.setFixedSize(0);
                            String r3 = iif.r(b29);
                            t8d t8dVar10 = profileActivity.z2;
                            hseVar.setText(rf6.Z(2131746245, r3, fc.R0((t8dVar10 == null || (wxcVar2 = t8dVar10.starref_program) == null) ? 0 : wxcVar2.commission_permille)));
                            break;
                        }
                    }
                } else {
                    hseVar.setFixedSize(0);
                    hseVar.setText(rf6.L0(2131754261));
                    break;
                }
                break;
            case 27:
                cc ccVar = (cc) view;
                ccVar.a(profileActivity.getThemedColor(ave.dk), R.drawable.filled_affiliate, rf6.L0(2131746247), null);
                t8d t8dVar11 = profileActivity.z2;
                if (t8dVar11 != null && (wxcVar3 = t8dVar11.starref_program) != null) {
                    str12 = fc.R0(wxcVar3.commission_permille);
                }
                ccVar.setPercent(str12);
                break;
            case 32:
                TextView textView = (TextView) view;
                textView.setPadding(pm.M(16.0f), pm.M(10.0f), pm.M(16.0f), pm.M(10.0f));
                if (i == profileActivity.u4) {
                    SpannableStringBuilder spannableStringBuilder5 = new SpannableStringBuilder("⚠️");
                    fn2 fn2Var = new fn2(R.drawable.round_warn);
                    fn2Var.d(pm.M(1.0f));
                    fn2Var.y = ave.u0(ave.fk, profileActivity.D0);
                    profileActivity.m7 = fn2Var;
                    spannableStringBuilder5.setSpan(fn2Var, 0, spannableStringBuilder5.length(), 33);
                    spannableStringBuilder5.append((CharSequence) " ");
                    spannableStringBuilder5.append((CharSequence) rf6.Z(2131746152, iif.l(profileActivity.getMessagesController().b2(Long.valueOf(profileActivity.h1)))));
                    textView.setText(spannableStringBuilder5);
                    break;
                }
                break;
            case 33:
                jo2 jo2Var = (jo2) view;
                if (profileActivity.I2 != null) {
                    i19 = ((e) profileActivity).currentAccount;
                    jo2Var.a(i19, profileActivity.getMessagesController().O0(Long.valueOf(profileActivity.I2.linked_community_id)));
                    break;
                } else if (profileActivity.h1 != 0 && (b22 = profileActivity.getMessagesController().b2(Long.valueOf(profileActivity.h1))) != null) {
                    i18 = ((e) profileActivity).currentAccount;
                    jo2Var.a(i18, profileActivity.getMessagesController().O0(Long.valueOf(b22.linked_community_id)));
                    break;
                }
                break;
            case 35:
                oc E0 = profileActivity.getMessagesController().E0();
                int i33 = i - profileActivity.q4;
                agd agdVar = (agd) E0.h;
                if (agdVar != null && i33 >= 0 && i33 < agdVar.keys.size()) {
                    String str19 = ((agd) E0.h).keys.get(i33).provider;
                    ((fd) view).a(E0.d(str19), str19, true, TextUtils.equals(str19, ((agd) E0.h).active_provider), false, true);
                    break;
                }
                break;
        }
    }

    @Override // vb9
    public final rc9 x(ViewGroup viewGroup, int i) {
        View xi5Var;
        View sw8Var;
        View view;
        int i2;
        byte b = 0;
        Context context = this.c;
        ProfileActivity profileActivity = this.e;
        switch (i) {
            case 1:
                xi5Var = new xi5(this.c, ave.F6, 18, 7, false, profileActivity.D0);
                break;
            case 2:
            case 19:
            case ws7.S /* 30 */:
                pw8 pw8Var = new pw8(18, profileActivity.D0, this.c, i == 30, i == 19);
                pw8Var.setContentDescriptionValueFirst(true);
                xi5Var = pw8Var;
                break;
            case 3:
                qw8 qw8Var = new qw8(this, context, profileActivity, profileActivity.D0);
                profileActivity.x6 = qw8Var;
                view = qw8Var;
                xi5Var = view;
                break;
            case 4:
                view = new r92(this, context, profileActivity.D0);
                xi5Var = view;
                break;
            case 5:
                View hr3Var = new hr3(context, profileActivity.D0);
                hr3Var.setPadding(pm.M(20.0f), pm.M(4.0f), 0, 0);
                xi5Var = hr3Var;
                break;
            case 6:
                xi5Var = new rw8(18, 70, profileActivity.D0, context, false);
                break;
            case 7:
                xi5Var = new iga(context, (dd8) null);
                break;
            case 8:
                xi5Var = new whf(profileActivity.H4 == -1 ? 9 : 6, 0, profileActivity.D0, this.c, true, false);
                break;
            case 9:
            case 10:
            case 14:
            case 16:
            case 29:
            default:
                hse hseVar = new hse(10, profileActivity.D0, context);
                hseVar.getTextView().setGravity(1);
                bwe.X(hseVar.getTextView(), ave.u6, profileActivity.D0);
                hseVar.getTextView().setMovementMethod(null);
                hseVar.setText(pm.E0());
                hseVar.getTextView().setPadding(0, pm.M(14.0f), 0, pm.M(14.0f));
                xi5Var = hseVar;
                break;
            case 11:
            case 31:
                sw8Var = new sw8(context, pm.M(i == 31 ? 12.0f : 6.0f));
                sw8Var.setTag(-33024);
                xi5Var = sw8Var;
                break;
            case 12:
                sw8Var = new tw8(this, context);
                sw8Var.setBackground(new ColorDrawable(0));
                sw8Var.setTag(-33024);
                xi5Var = sw8Var;
                break;
            case 13:
                if (profileActivity.R.getParent() != null) {
                    ((ViewGroup) profileActivity.R.getParent()).removeView(profileActivity.R);
                }
                View view2 = profileActivity.R;
                view2.setTag(-33024);
                xi5Var = view2;
                break;
            case 15:
                view = new vw8(this, context, profileActivity.D0);
                xi5Var = view;
                break;
            case 17:
                xi5Var = new hse(context, profileActivity.D0);
                break;
            case 18:
            case 24:
                xi5Var = new e09(i == 18 ? (byte) 0 : (byte) 1, profileActivity.D0, context);
                break;
            case 20:
                xi5Var = new vre(18, profileActivity.D0, context, false);
                break;
            case 21:
                xi5Var = new sz8(context, profileActivity.D0);
                break;
            case 22:
                xi5Var = new uw8(context, profileActivity.D0);
                break;
            case 23:
                view = new nw8(this, profileActivity);
                xi5Var = view;
                break;
            case 25:
                FrameLayout frameLayout = new FrameLayout(context);
                k61 k61Var = new k61(profileActivity.D0, context, true);
                k61Var.f();
                k61Var.i(rf6.M0(2131746239, null), false, true);
                k61Var.setOnClickListener(new kw8(this, r6));
                frameLayout.addView(k61Var, g2i.d(-1, 48.0f, ws7.D1, 18.0f, 14.0f, 18.0f, 14.0f));
                view = frameLayout;
                xi5Var = view;
                break;
            case 26:
                xi5Var = new hse(context, profileActivity.D0);
                break;
            case 27:
                xi5Var = new cc(context, profileActivity.D0);
                break;
            case 28:
                View b72Var = new b72(context, (byte) 22);
                b72Var.setTag(-33024);
                xi5Var = b72Var;
                break;
            case 32:
                xi5Var = new ix8(profileActivity, context);
                break;
            case 33:
                xi5Var = new jo2(context, profileActivity.D0);
                break;
            case 34:
                FrameLayout frameLayout2 = new FrameLayout(context);
                k61 k61Var2 = new k61(profileActivity.D0, context, true);
                k61Var2.f();
                k61Var2.i(rf6.M0(2131754290, null), false, true);
                k61Var2.setOnClickListener(new kw8(this, b));
                frameLayout2.addView(k61Var2, g2i.d(-1, 48.0f, ws7.D1, 18.0f, 10.0f, 18.0f, 10.0f));
                view = frameLayout2;
                xi5Var = view;
                break;
            case 35:
                i2 = ((e) profileActivity).currentAccount;
                xi5Var = new fd(i2, profileActivity.D0, context);
                break;
        }
        if (i != 13) {
            xi5Var.setLayoutParams(new dc9(-1, -2));
        }
        return new bb9(xi5Var);
    }

    @Override // vb9
    public final void y(rc9 rc9Var) {
        View view = rc9Var.a;
        ProfileActivity profileActivity = this.e;
        if (view == profileActivity.R) {
            profileActivity.T = true;
        }
        if (view instanceof bse) {
            ((bse) view).a.setLoading(profileActivity.x5);
            ((bse) view).b.setLoading(profileActivity.x5);
        }
    }

    @Override // vb9
    public final void z(rc9 rc9Var) {
        View view = rc9Var.a;
        ProfileActivity profileActivity = this.e;
        if (view == profileActivity.R) {
            profileActivity.T = false;
        }
    }
}
