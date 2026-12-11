// default package

import android.graphics.RectF;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;
import org.telegram.ui.PopupNotificationActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class w0 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ w0(int i, ca7 ca7Var) {
        this.a = (byte) 18;
        this.b = i;
        this.c = ca7Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i;
        byte b = this.a;
        byte b2 = 2;
        int i2 = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ((xkc) obj).a(Integer.valueOf(i2));
                break;
            case 1:
                ((m) obj).a(Integer.valueOf(i2));
                break;
            case 2:
                boolean[] zArr = (boolean[]) obj;
                boolean z = !zArr[i2];
                zArr[i2] = z;
                ((ri2) view).c(z, true);
                break;
            case 3:
                ((hw1) obj).m8(i2);
                break;
            case 4:
                boolean z2 = ChatAttachAlertPhotoLayout.J1;
                b32 b32Var = ((ChatAttachAlertPhotoLayout) obj).d;
                b32Var.g2.getActionBarMenuOnItemClick().b(i2);
                b32Var.h2.w(true);
                break;
            case 5:
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) obj).getSwipeBack().e(i2);
                break;
            case 6:
                q54 q54Var = (q54) obj;
                if (q54Var.n != null && i2 != q54Var.s) {
                    ggc ggcVar = q54Var.r;
                    if (ggcVar != null) {
                        ggcVar.A = i2;
                    }
                    q54Var.b(i2, true);
                    q54Var.n.a(Integer.valueOf(i2));
                    break;
                }
                break;
            case 7:
                ((ac4) obj).c.a(Integer.valueOf(i2));
                break;
            case 8:
                ed4 ed4Var = (ed4) obj;
                cd4 cd4Var = ed4Var.L;
                if (cd4Var != null && i2 < cd4Var.l.size()) {
                    ((yc4) ed4Var.L.l.get(i2)).getClass();
                    ((yc4) ed4Var.L.l.get(i2)).c.run();
                    break;
                }
                break;
            case 9:
                ((ud5) obj).h1.x(i2, true);
                break;
            case 10:
                ud5 ud5Var = (ud5) ((tg5) obj).d;
                ud5Var.z0(i2);
                ud5Var.dismiss();
                break;
            case 11:
                bp6 bp6Var = (bp6) obj;
                if (!bp6Var.c.p() && !bp6Var.c.I) {
                    int o0 = bp6Var.o0(i2);
                    if (bp6Var.c.getCurrentPosition() == o0) {
                        Object d0 = bp6Var.d0();
                        if (d0 instanceof ap6) {
                            ((ap6) d0).w();
                            break;
                        }
                    } else {
                        bp6Var.v0(o0, true);
                        bp6Var.c.C(o0);
                        break;
                    }
                }
                break;
            case 12:
                ((zr6) obj).S.j1(i2 + 8);
                break;
            case 13:
                xib xibVar = (xib) obj;
                boolean contains = xibVar.e.contains(Integer.valueOf(i2));
                ArrayList arrayList = xibVar.e;
                if (!contains) {
                    arrayList.add(Integer.valueOf(i2));
                } else if (arrayList.size() > 1) {
                    xibVar.e.remove(Integer.valueOf(i2));
                }
                am.e0(xibVar.b, new vn7(xibVar, r7));
                break;
            case 14:
                ((ms7) obj).A1(i2);
                break;
            case 15:
                e28 e28Var = (e28) obj;
                if (e28Var.e.getAdapter() instanceof s34) {
                    y44 y44Var = ((s34) e28Var.e.getAdapter()).c;
                    if ((i2 != 1 && i2 != 2) || !y44Var.x1) {
                        if (i2 == 0 && y44Var.w1) {
                            y44Var.P(true, true, false);
                            break;
                        }
                    } else {
                        y44Var.P(true, false, i2 == 1);
                        break;
                    }
                }
                e28Var.e.x(i2, false);
                break;
            case 16:
                hf8 hf8Var = (hf8) obj;
                o8 o8Var = hf8Var.L;
                if (o8Var != null && o8Var.isShowing()) {
                    hf8Var.L.d(true);
                }
                if (i2 == 0) {
                    ck.J(hf8Var.getParentActivity(), hf8Var.I.a(), new df8(hf8Var, (byte) 4));
                    break;
                } else {
                    hf8Var.b0(hf8Var.b, hf8Var.c, true, 0);
                    hf8Var.finishFragment();
                    break;
                }
                break;
            case 17:
                vg8 vg8Var = (vg8) obj;
                o8 o8Var2 = vg8Var.n0;
                if (o8Var2 != null && o8Var2.isShowing()) {
                    vg8Var.n0.d(true);
                }
                if (i2 == 0) {
                    ck.J(vg8Var.getParentActivity(), vg8Var.V.a(), new og8(vg8Var, b2));
                    break;
                } else {
                    vg8Var.k0(0, true);
                    break;
                }
                break;
            case 18:
                ca7 ca7Var = (ca7) obj;
                int i3 = PopupNotificationActivity.c0;
                TL_keyboard.KeyboardButtonProto keyboardButtonProto = (TL_keyboard.KeyboardButtonProto) view.getTag();
                if (keyboardButtonProto != null) {
                    am.f3(new gd7((Object) ifa.B(i2), ca7.B0(ca7Var.k), ca7Var.f1(), (Object) keyboardButtonProto.getData(), (byte) 17));
                    break;
                }
                break;
            case 19:
                ((sv8) obj).b.x(i2, true);
                break;
            case 20:
                psc pscVar = (psc) obj;
                if (pscVar.V == null && view.getAlpha() != 0.0f) {
                    pscVar.c(i2, true);
                    break;
                }
                break;
            case 21:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF = ProfileActivity.s7;
                if (i2 == 0) {
                    sx8 sx8Var = profileActivity.O;
                    if (!sx8Var.F1) {
                        if (era.x0(sx8Var.getClosestTab())) {
                            sx8 sx8Var2 = profileActivity.O;
                            profileActivity.O.Y0(sx8Var2.x1(sx8Var2.getClosestTab()), profileActivity.a(), profileActivity);
                            break;
                        } else if (profileActivity.getMessagesController().l5()) {
                            profileActivity.getMessagesController().a4.edit().putBoolean("story_keep", true).apply();
                            bkb D = bkb.D(profileActivity.getParentActivity(), profileActivity.getCurrentAccount());
                            D.y = new rx8(profileActivity);
                            D.R(null);
                            break;
                        } else {
                            profileActivity.showDialog(new os8((e) profileActivity, 14, true));
                            break;
                        }
                    }
                }
                if (era.x0(profileActivity.O.getClosestTab())) {
                    long a = profileActivity.a();
                    sx8 sx8Var3 = profileActivity.O;
                    int x1 = sx8Var3.x1(sx8Var3.getClosestTab());
                    String v = profileActivity.getMessagesController().O1().v(x1, a);
                    s71 s71Var = profileActivity.D5;
                    if (s71Var != null) {
                        s71Var.run();
                        profileActivity.D5 = null;
                    }
                    e41.e();
                    ArrayList arrayList2 = new ArrayList();
                    SparseArray<ca7> actionModeSelected = profileActivity.O.getActionModeSelected();
                    if (actionModeSelected != null) {
                        for (int i4 = 0; i4 < actionModeSelected.size(); i4++) {
                            TL_stories.StoryItem storyItem = actionModeSelected.valueAt(i4).l;
                            if (storyItem != null) {
                                arrayList2.add(storyItem);
                            }
                        }
                    }
                    profileActivity.O.F(false);
                    if (!arrayList2.isEmpty()) {
                        gd7 gd7Var = new gd7((Object) profileActivity, a, x1, (Object) arrayList2, (byte) 16);
                        profileActivity.getMessagesController().O1().e0(x1, a, arrayList2);
                        m41.b0(profileActivity).K(R.raw.chats_archived, am.V2(jh6.G(arrayList2.size(), "StoryRemovedFromAlbumTitle", v)), jh6.M0(2131743459, null), gd7Var).j();
                        break;
                    }
                } else {
                    long e = profileActivity.getUserConfig().e();
                    s71 s71Var2 = profileActivity.D5;
                    if (s71Var2 != null) {
                        s71Var2.run();
                        profileActivity.D5 = null;
                    }
                    e41.e();
                    boolean z3 = profileActivity.O.getClosestTab() == 9;
                    ArrayList arrayList3 = new ArrayList();
                    SparseArray<ca7> actionModeSelected2 = profileActivity.O.getActionModeSelected();
                    if (actionModeSelected2 != null) {
                        i = 0;
                        for (int i5 = 0; i5 < actionModeSelected2.size(); i5++) {
                            TL_stories.StoryItem storyItem2 = actionModeSelected2.valueAt(i5).l;
                            if (storyItem2 != null) {
                                arrayList3.add(storyItem2);
                                i++;
                            }
                        }
                    } else {
                        i = 0;
                    }
                    profileActivity.O.F(false);
                    if (z3) {
                        profileActivity.O.j1(8);
                    }
                    if (!arrayList3.isEmpty()) {
                        boolean[] zArr2 = new boolean[arrayList3.size()];
                        for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                            TL_stories.StoryItem storyItem3 = (TL_stories.StoryItem) arrayList3.get(i6);
                            zArr2[i6] = storyItem3.pinned;
                            storyItem3.pinned = z3;
                        }
                        profileActivity.getMessagesController().O1().q0(e, arrayList3, false);
                        boolean[] zArr3 = {false};
                        boolean z4 = z3;
                        profileActivity.D5 = new s71((Object) profileActivity, e, (Object) arrayList3, z3, (byte) 9);
                        tf7 tf7Var = new tf7((Object) profileActivity, (Object) zArr3, (Object) arrayList3, (Object) zArr2, e, (byte) 13);
                        (z4 ? m41.b0(profileActivity).L(R.raw.contact_check, jh6.G(i, "StorySavedTitle", new Object[0]), jh6.M0(2131744057, null), jh6.M0(2131743459, null), tf7Var).j() : m41.b0(profileActivity).J(R.raw.chats_archived, jh6.G(i, "StoryArchived", new Object[0]), jh6.M0(2131743459, null), 5000, false, tf7Var).j()).w = new bk8(profileActivity, zArr3, (byte) 25);
                        break;
                    }
                }
                break;
            case 22:
                o79 o79Var = ((b79) obj).h;
                gb5 gb5Var = o79Var.d;
                ArrayList arrayList4 = o79Var.n;
                if (i2 >= 0 && i2 < arrayList4.size()) {
                    o79Var.w = true;
                    o79Var.h.a(i2, true);
                    int i7 = ((z69) arrayList4.get(i2)).d;
                    int K0 = gb5Var.K0();
                    if ((gb5Var.m(i7) != null || Math.abs(i7 - K0) <= o79Var.r * 9) && uma.c()) {
                        t69 t69Var = new t69(o79Var.getContext());
                        t69Var.a = ((z69) arrayList4.get(i2)).d;
                        gb5Var.v0(t69Var);
                        break;
                    } else {
                        o79Var.c.G0();
                        n17 n17Var = o79Var.f;
                        n17Var.b = K0 < i7 ? (byte) 0 : (byte) 1;
                        n17Var.d(i7, 0, false, false);
                        break;
                    }
                }
                break;
            case 23:
                qj qjVar = (qj) obj;
                EditTextBoldCursor editTextBoldCursor = qjVar.i1;
                am.w1(editTextBoldCursor);
                qjVar.j1.a(Integer.valueOf(i2), editTextBoldCursor.getText().toString());
                qjVar.dismiss();
                break;
            case 24:
                ((ko9) obj).Q.f4(i2);
                break;
            case 25:
                ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = (ScrollSlidingTextTabStrip) obj;
                int i8 = ScrollSlidingTextTabStrip.q0;
                scrollSlidingTextTabStrip.h(view, i2, scrollSlidingTextTabStrip.a.indexOfChild(view));
                break;
            case 26:
                jza jzaVar = ((kza) obj).a2;
                int i9 = jza.w;
                jzaVar.a(i2);
                break;
            case 27:
                ((jza) obj).a(i2);
                break;
            default:
                cab cabVar = (cab) obj;
                cabVar.i0.C(i2);
                cabVar.q0(i2, true);
                break;
        }
    }

    public /* synthetic */ w0(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
