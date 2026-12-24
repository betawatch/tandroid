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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w0 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ w0(int i, fc7 fc7Var) {
        this.a = (byte) 18;
        this.b = i;
        this.c = fc7Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i;
        byte b = this.a;
        byte b2 = 2;
        byte b3 = 3;
        int i2 = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ((cqc) obj).a(Integer.valueOf(i2));
                break;
            case 1:
                ((m) obj).a(Integer.valueOf(i2));
                break;
            case 2:
                boolean[] zArr = (boolean[]) obj;
                boolean z = !zArr[i2];
                zArr[i2] = z;
                ((dj2) view).c(z, true);
                break;
            case 3:
                ((zv1) obj).k8(i2);
                break;
            case 4:
                boolean z2 = ChatAttachAlertPhotoLayout.Q1;
                u22 u22Var = ((ChatAttachAlertPhotoLayout) obj).d;
                u22Var.g2.getActionBarMenuOnItemClick().b(i2);
                u22Var.h2.v(true);
                break;
            case 5:
                ((ActionBarPopupWindow$ActionBarPopupWindowLayout) obj).getSwipeBack().e(i2);
                break;
            case 6:
                f64 f64Var = (f64) obj;
                if (f64Var.n != null && i2 != f64Var.s) {
                    ykc ykcVar = f64Var.r;
                    if (ykcVar != null) {
                        ykcVar.A = i2;
                    }
                    f64Var.b(i2, true);
                    f64Var.n.a(Integer.valueOf(i2));
                    break;
                }
                break;
            case 7:
                ((oc4) obj).c.a(Integer.valueOf(i2));
                break;
            case 8:
                sd4 sd4Var = (sd4) obj;
                qd4 qd4Var = sd4Var.L;
                if (qd4Var != null && i2 < qd4Var.l.size()) {
                    ((md4) sd4Var.L.l.get(i2)).getClass();
                    ((md4) sd4Var.L.l.get(i2)).c.run();
                    break;
                }
                break;
            case 9:
                ((ff5) obj).h1.x(i2, true);
                break;
            case 10:
                ff5 ff5Var = (ff5) ((ei5) obj).d;
                ff5Var.A0(i2);
                ff5Var.dismiss();
                break;
            case 11:
                qq6 qq6Var = (qq6) obj;
                if (!qq6Var.c.s() && !qq6Var.c.I) {
                    int n0 = qq6Var.n0(i2);
                    if (qq6Var.c.getCurrentPosition() == n0) {
                        Object c0 = qq6Var.c0();
                        if (c0 instanceof pq6) {
                            ((pq6) c0).v();
                            break;
                        }
                    } else {
                        qq6Var.v0(n0, true);
                        qq6Var.c.E(n0);
                        break;
                    }
                }
                break;
            case 12:
                ((bu6) obj).S.l1(i2 + 8);
                break;
            case 13:
                tmb tmbVar = (tmb) obj;
                boolean contains = tmbVar.e.contains(Integer.valueOf(i2));
                ArrayList arrayList = tmbVar.e;
                if (!contains) {
                    arrayList.add(Integer.valueOf(i2));
                } else if (arrayList.size() > 1) {
                    tmbVar.e.remove(Integer.valueOf(i2));
                }
                bm.e0(tmbVar.b, new qc7(tmbVar, b3));
                break;
            case 14:
                ((su7) obj).x1(i2);
                break;
            case 15:
                c58 c58Var = (c58) obj;
                if (c58Var.e.getAdapter() instanceof h44) {
                    n54 n54Var = ((h44) c58Var.e.getAdapter()).c;
                    if ((i2 != 1 && i2 != 2) || !n54Var.x1) {
                        if (i2 == 0 && n54Var.w1) {
                            n54Var.O(true, true, false);
                            break;
                        }
                    } else {
                        n54Var.O(true, false, i2 == 1);
                        break;
                    }
                }
                c58Var.e.x(i2, false);
                break;
            case 16:
                ei8 ei8Var = (ei8) obj;
                o8 o8Var = ei8Var.L;
                if (o8Var != null && o8Var.isShowing()) {
                    ei8Var.L.d(true);
                }
                if (i2 == 0) {
                    dk.J(ei8Var.getParentActivity(), ei8Var.I.a(), new ai8(ei8Var, (byte) 4));
                    break;
                } else {
                    ei8Var.a0(ei8Var.b, ei8Var.c, true, 0);
                    ei8Var.finishFragment();
                    break;
                }
                break;
            case 17:
                rj8 rj8Var = (rj8) obj;
                o8 o8Var2 = rj8Var.n0;
                if (o8Var2 != null && o8Var2.isShowing()) {
                    rj8Var.n0.d(true);
                }
                if (i2 == 0) {
                    dk.J(rj8Var.getParentActivity(), rj8Var.V.a(), new kj8(rj8Var, b2));
                    break;
                } else {
                    rj8Var.j0(0, true);
                    break;
                }
                break;
            case 18:
                fc7 fc7Var = (fc7) obj;
                int i3 = PopupNotificationActivity.c0;
                TL_keyboard.KeyboardButtonProto keyboardButtonProto = (TL_keyboard.KeyboardButtonProto) view.getTag();
                if (keyboardButtonProto != null) {
                    bm.g3(new kf7((Object) pia.B(i2), fc7.E0(fc7Var.k), fc7Var.i1(), (Object) keyboardButtonProto.getData(), (byte) 17));
                    break;
                }
                break;
            case 19:
                ((my8) obj).b.x(i2, true);
                break;
            case 20:
                byc bycVar = (byc) obj;
                if (bycVar.V == null && view.getAlpha() != 0.0f) {
                    bycVar.c(i2, true);
                    break;
                }
                break;
            case 21:
                ProfileActivity profileActivity = (ProfileActivity) obj;
                RectF rectF = ProfileActivity.g7;
                if (i2 == 0) {
                    o09 o09Var = profileActivity.O;
                    if (!o09Var.o1) {
                        if (kua.z0(o09Var.getClosestTab())) {
                            o09 o09Var2 = profileActivity.O;
                            profileActivity.O.a1(o09Var2.y1(o09Var2.getClosestTab()), profileActivity.a(), profileActivity);
                            break;
                        } else if (profileActivity.getMessagesController().n5()) {
                            profileActivity.getMessagesController().a4.edit().putBoolean("story_keep", true).apply();
                            xnb D = xnb.D(profileActivity.getParentActivity(), profileActivity.getCurrentAccount());
                            D.y = new w19(profileActivity);
                            D.R(null);
                            break;
                        } else {
                            profileActivity.showDialog(new lv8((e) profileActivity, 14, true));
                            break;
                        }
                    }
                }
                if (kua.z0(profileActivity.O.getClosestTab())) {
                    long a = profileActivity.a();
                    o09 o09Var3 = profileActivity.O;
                    int y1 = o09Var3.y1(o09Var3.getClosestTab());
                    String v = profileActivity.getMessagesController().Q1().v(y1, a);
                    s71 s71Var = profileActivity.E5;
                    if (s71Var != null) {
                        s71Var.run();
                        profileActivity.E5 = null;
                    }
                    b41.e();
                    ArrayList arrayList2 = new ArrayList();
                    SparseArray<fc7> actionModeSelected = profileActivity.O.getActionModeSelected();
                    if (actionModeSelected != null) {
                        for (int i4 = 0; i4 < actionModeSelected.size(); i4++) {
                            TL_stories.StoryItem storyItem = actionModeSelected.valueAt(i4).l;
                            if (storyItem != null) {
                                arrayList2.add(storyItem);
                            }
                        }
                    }
                    profileActivity.O.E(false);
                    if (!arrayList2.isEmpty()) {
                        kf7 kf7Var = new kf7((Object) profileActivity, a, y1, (Object) arrayList2, (byte) 16);
                        profileActivity.getMessagesController().Q1().e0(y1, a, arrayList2);
                        j41.b0(profileActivity).K(R.raw.chats_archived, bm.W2(wi6.G(arrayList2.size(), "StoryRemovedFromAlbumTitle", v)), wi6.M0(2131743362, null), kf7Var).j();
                        break;
                    }
                } else {
                    long e = profileActivity.getUserConfig().e();
                    s71 s71Var2 = profileActivity.E5;
                    if (s71Var2 != null) {
                        s71Var2.run();
                        profileActivity.E5 = null;
                    }
                    b41.e();
                    boolean z3 = profileActivity.O.getClosestTab() == 9;
                    ArrayList arrayList3 = new ArrayList();
                    SparseArray<fc7> actionModeSelected2 = profileActivity.O.getActionModeSelected();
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
                    profileActivity.O.E(false);
                    if (z3) {
                        profileActivity.O.l1(8);
                    }
                    if (!arrayList3.isEmpty()) {
                        boolean[] zArr2 = new boolean[arrayList3.size()];
                        for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                            TL_stories.StoryItem storyItem3 = (TL_stories.StoryItem) arrayList3.get(i6);
                            zArr2[i6] = storyItem3.pinned;
                            storyItem3.pinned = z3;
                        }
                        profileActivity.getMessagesController().Q1().q0(e, arrayList3, false);
                        boolean[] zArr3 = {false};
                        boolean z4 = z3;
                        profileActivity.E5 = new s71((Object) profileActivity, e, (Object) arrayList3, z3, (byte) 9);
                        rh7 rh7Var = new rh7((Object) profileActivity, (Object) zArr3, (Object) arrayList3, (Object) zArr2, e, (byte) 13);
                        (z4 ? j41.b0(profileActivity).L(R.raw.contact_check, wi6.G(i, "StorySavedTitle", new Object[0]), wi6.M0(2131743962, null), wi6.M0(2131743362, null), rh7Var).j() : j41.b0(profileActivity).J(R.raw.chats_archived, wi6.G(i, "StoryArchived", new Object[0]), wi6.M0(2131743362, null), 5000, false, rh7Var).j()).w = new d09(profileActivity, zArr3, b3);
                        break;
                    }
                }
                break;
            case 22:
                qa9 qa9Var = ((da9) obj).h;
                jc5 jc5Var = qa9Var.d;
                ArrayList arrayList4 = qa9Var.n;
                if (i2 >= 0 && i2 < arrayList4.size()) {
                    qa9Var.w = true;
                    qa9Var.h.a(i2, true);
                    int i7 = ((ba9) arrayList4.get(i2)).d;
                    int K0 = jc5Var.K0();
                    if ((jc5Var.m(i7) != null || Math.abs(i7 - K0) <= qa9Var.r * 9) && hqa.c()) {
                        v99 v99Var = new v99(qa9Var.getContext());
                        v99Var.a = ((ba9) arrayList4.get(i2)).d;
                        jc5Var.v0(v99Var);
                        break;
                    } else {
                        qa9Var.c.I0();
                        q37 q37Var = qa9Var.f;
                        q37Var.b = K0 < i7 ? 0 : 1;
                        q37Var.d(i7, 0, false, false);
                        break;
                    }
                }
                break;
            case 23:
                rj rjVar = (rj) obj;
                EditTextBoldCursor editTextBoldCursor = rjVar.i1;
                bm.x1(editTextBoldCursor);
                rjVar.j1.a(Integer.valueOf(i2), editTextBoldCursor.getText().toString());
                rjVar.dismiss();
                break;
            case 24:
                ((sr9) obj).Q.g4(i2);
                break;
            case 25:
                ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = (ScrollSlidingTextTabStrip) obj;
                int i8 = ScrollSlidingTextTabStrip.q0;
                scrollSlidingTextTabStrip.h(view, i2, scrollSlidingTextTabStrip.a.indexOfChild(view));
                break;
            case 26:
                t2b t2bVar = ((u2b) obj).a2;
                int i9 = t2b.w;
                t2bVar.a(i2);
                break;
            case 27:
                ((t2b) obj).a(i2);
                break;
            default:
                pdb pdbVar = (pdb) obj;
                pdbVar.i0.E(i2);
                pdbVar.q0(i2, true);
                break;
        }
    }

    public /* synthetic */ w0(Object obj, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
    }
}
