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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class w0 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ w0(int i, k97 k97Var) {
        this.a = (byte) 18;
        this.b = i;
        this.c = k97Var;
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
                ((mkc) obj).a(Integer.valueOf(i2));
                break;
            case 1:
                ((m) obj).a(Integer.valueOf(i2));
                break;
            case 2:
                boolean[] zArr = (boolean[]) obj;
                boolean z = !zArr[i2];
                zArr[i2] = z;
                ((ni2) view).c(z, true);
                break;
            case 3:
                ((gw1) obj).l8(i2);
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
                o54 o54Var = (o54) obj;
                if (o54Var.n != null && i2 != o54Var.s) {
                    yfc yfcVar = o54Var.r;
                    if (yfcVar != null) {
                        yfcVar.A = i2;
                    }
                    o54Var.b(i2, true);
                    o54Var.n.a(Integer.valueOf(i2));
                    break;
                }
                break;
            case 7:
                ((xb4) obj).c.a(Integer.valueOf(i2));
                break;
            case 8:
                bd4 bd4Var = (bd4) obj;
                zc4 zc4Var = bd4Var.L;
                if (zc4Var != null && i2 < zc4Var.l.size()) {
                    ((vc4) bd4Var.L.l.get(i2)).getClass();
                    ((vc4) bd4Var.L.l.get(i2)).c.run();
                    break;
                }
                break;
            case 9:
                ((pc5) obj).h1.x(i2, true);
                break;
            case 10:
                pc5 pc5Var = (pc5) ((pf5) obj).d;
                pc5Var.z0(i2);
                pc5Var.dismiss();
                break;
            case 11:
                wn6 wn6Var = (wn6) obj;
                if (!wn6Var.c.r() && !wn6Var.c.I) {
                    int n0 = wn6Var.n0(i2);
                    if (wn6Var.c.getCurrentPosition() == n0) {
                        Object c0 = wn6Var.c0();
                        if (c0 instanceof vn6) {
                            ((vn6) c0).w();
                            break;
                        }
                    } else {
                        wn6Var.u0(n0, true);
                        wn6Var.c.E(n0);
                        break;
                    }
                }
                break;
            case 12:
                ((vq6) obj).S.j1(i2 + 8);
                break;
            case 13:
                gib gibVar = (gib) obj;
                boolean contains = gibVar.e.contains(Integer.valueOf(i2));
                ArrayList arrayList = gibVar.e;
                if (!contains) {
                    arrayList.add(Integer.valueOf(i2));
                } else if (arrayList.size() > 1) {
                    gibVar.e.remove(Integer.valueOf(i2));
                }
                ul.e0(gibVar.b, new cn7(gibVar, r7));
                break;
            case 14:
                ((rr7) obj).v1(i2);
                break;
            case 15:
                k18 k18Var = (k18) obj;
                if (k18Var.e.getAdapter() instanceof q34) {
                    w44 w44Var = ((q34) k18Var.e.getAdapter()).c;
                    if ((i2 != 1 && i2 != 2) || !w44Var.x1) {
                        if (i2 == 0 && w44Var.w1) {
                            w44Var.P(true, true, false);
                            break;
                        }
                    } else {
                        w44Var.P(true, false, i2 == 1);
                        break;
                    }
                }
                k18Var.e.x(i2, false);
                break;
            case 16:
                le8 le8Var = (le8) obj;
                o8 o8Var = le8Var.L;
                if (o8Var != null && o8Var.isShowing()) {
                    le8Var.L.d(true);
                }
                if (i2 == 0) {
                    xj.J(le8Var.getParentActivity(), le8Var.I.a(), new he8(le8Var, (byte) 4));
                    break;
                } else {
                    le8Var.a0(le8Var.b, le8Var.c, true, 0);
                    le8Var.finishFragment();
                    break;
                }
                break;
            case 17:
                zf8 zf8Var = (zf8) obj;
                o8 o8Var2 = zf8Var.n0;
                if (o8Var2 != null && o8Var2.isShowing()) {
                    zf8Var.n0.d(true);
                }
                if (i2 == 0) {
                    xj.J(zf8Var.getParentActivity(), zf8Var.V.a(), new sf8(zf8Var, b2));
                    break;
                } else {
                    zf8Var.j0(0, true);
                    break;
                }
                break;
            case 18:
                k97 k97Var = (k97) obj;
                int i3 = PopupNotificationActivity.c0;
                TL_keyboard.KeyboardButtonProto keyboardButtonProto = (TL_keyboard.KeyboardButtonProto) view.getTag();
                if (keyboardButtonProto != null) {
                    ul.e3(new nc7((Object) vea.B(i2), k97.B0(k97Var.k), k97Var.f1(), (Object) keyboardButtonProto.getData(), (byte) 17));
                    break;
                }
                break;
            case 19:
                ((wu8) obj).b.x(i2, true);
                break;
            case 20:
                gsc gscVar = (gsc) obj;
                if (gscVar.V == null && view.getAlpha() != 0.0f) {
                    gscVar.c(i2, true);
                    break;
                }
                break;
            case 21:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF = ProfileActivity.s7;
                if (i2 == 0) {
                    vw8 vw8Var = profileActivity.O;
                    if (!vw8Var.F1) {
                        if (oqa.x0(vw8Var.getClosestTab())) {
                            vw8 vw8Var2 = profileActivity.O;
                            profileActivity.O.Y0(vw8Var2.x1(vw8Var2.getClosestTab()), profileActivity.a(), profileActivity);
                            break;
                        } else if (profileActivity.getMessagesController().l5()) {
                            profileActivity.getMessagesController().a4.edit().putBoolean("story_keep", true).apply();
                            kjb D = kjb.D(profileActivity.getParentActivity(), profileActivity.getCurrentAccount());
                            D.y = new uw8(profileActivity);
                            D.R(null);
                            break;
                        } else {
                            profileActivity.showDialog(new tr8((e) profileActivity, 14, true));
                            break;
                        }
                    }
                }
                if (oqa.x0(profileActivity.O.getClosestTab())) {
                    long a = profileActivity.a();
                    vw8 vw8Var3 = profileActivity.O;
                    int x1 = vw8Var3.x1(vw8Var3.getClosestTab());
                    String v = profileActivity.getMessagesController().O1().v(x1, a);
                    n71 n71Var = profileActivity.D5;
                    if (n71Var != null) {
                        n71Var.run();
                        profileActivity.D5 = null;
                    }
                    z31.e();
                    ArrayList arrayList2 = new ArrayList();
                    SparseArray<k97> actionModeSelected = profileActivity.O.getActionModeSelected();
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
                        nc7 nc7Var = new nc7((Object) profileActivity, a, x1, (Object) arrayList2, (byte) 16);
                        profileActivity.getMessagesController().O1().e0(x1, a, arrayList2);
                        h41.b0(profileActivity).K(R.raw.chats_archived, ul.U2(fg6.G(arrayList2.size(), "StoryRemovedFromAlbumTitle", v)), fg6.M0(2131743482, null), nc7Var).j();
                        break;
                    }
                } else {
                    long e = profileActivity.getUserConfig().e();
                    n71 n71Var2 = profileActivity.D5;
                    if (n71Var2 != null) {
                        n71Var2.run();
                        profileActivity.D5 = null;
                    }
                    z31.e();
                    boolean z3 = profileActivity.O.getClosestTab() == 9;
                    ArrayList arrayList3 = new ArrayList();
                    SparseArray<k97> actionModeSelected2 = profileActivity.O.getActionModeSelected();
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
                        profileActivity.D5 = new n71((Object) profileActivity, e, (Object) arrayList3, z3, (byte) 9);
                        af7 af7Var = new af7((Object) profileActivity, (Object) zArr3, (Object) arrayList3, (Object) zArr2, e, (byte) 13);
                        (z4 ? h41.b0(profileActivity).L(R.raw.contact_check, fg6.G(i, "StorySavedTitle", new Object[0]), fg6.M0(2131744080, null), fg6.M0(2131743482, null), af7Var).j() : h41.b0(profileActivity).J(R.raw.chats_archived, fg6.G(i, "StoryArchived", new Object[0]), fg6.M0(2131743482, null), 5000, false, af7Var).j()).w = new yo8(profileActivity, zArr3, (byte) 22);
                        break;
                    }
                }
                break;
            case 22:
                s69 s69Var = ((e69) obj).h;
                ba5 ba5Var = s69Var.d;
                ArrayList arrayList4 = s69Var.n;
                if (i2 >= 0 && i2 < arrayList4.size()) {
                    s69Var.w = true;
                    s69Var.h.a(i2, true);
                    int i7 = ((c69) arrayList4.get(i2)).d;
                    int K0 = ba5Var.K0();
                    if ((ba5Var.m(i7) != null || Math.abs(i7 - K0) <= s69Var.r * 9) && fma.c()) {
                        w59 w59Var = new w59(s69Var.getContext());
                        w59Var.a = ((c69) arrayList4.get(i2)).d;
                        ba5Var.v0(w59Var);
                        break;
                    } else {
                        s69Var.c.G0();
                        v07 v07Var = s69Var.f;
                        v07Var.b = K0 < i7 ? (byte) 0 : (byte) 1;
                        v07Var.o(i7, 0, false, false);
                        break;
                    }
                }
                break;
            case 23:
                lj ljVar = (lj) obj;
                EditTextBoldCursor editTextBoldCursor = ljVar.i1;
                ul.v1(editTextBoldCursor);
                ljVar.j1.a(Integer.valueOf(i2), editTextBoldCursor.getText().toString());
                ljVar.dismiss();
                break;
            case 24:
                ((yn9) obj).Q.f4(i2);
                break;
            case 25:
                ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = (ScrollSlidingTextTabStrip) obj;
                int i8 = ScrollSlidingTextTabStrip.p0;
                scrollSlidingTextTabStrip.g(view, i2, scrollSlidingTextTabStrip.a.indexOfChild(view));
                break;
            case 26:
                uya uyaVar = ((vya) obj).a2;
                int i9 = uya.w;
                uyaVar.a(i2);
                break;
            case 27:
                ((uya) obj).a(i2);
                break;
            default:
                l9b l9bVar = (l9b) obj;
                l9bVar.i0.E(i2);
                l9bVar.p0(i2, true);
                break;
        }
    }

    public /* synthetic */ w0(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
