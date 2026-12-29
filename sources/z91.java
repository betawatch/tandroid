// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.os.Bundle;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class z91 extends GestureDetector.SimpleOnGestureListener {
    public final /* synthetic */ Context a;
    public final /* synthetic */ ba1 b;

    public z91(ba1 ba1Var, Context context) {
        this.b = ba1Var;
        this.a = context;
    }

    public final ca1 a(float f, float f2) {
        ca1 ca1Var;
        ba1 ba1Var = this.b;
        if (ba1Var.n != null) {
            int i = ba1Var.e;
            float measuredWidth = ba1Var.getMeasuredWidth() / 7.0f;
            float M = nm.M(52.0f);
            int M2 = nm.M(44.0f) / 2;
            int i2 = 0;
            for (int i3 = 0; i3 < ba1Var.d; i3++) {
                float f3 = (measuredWidth / 2.0f) + (i * measuredWidth);
                float M3 = (M / 2.0f) + (i2 * M) + nm.M(44.0f);
                float f4 = M2;
                if (f >= f3 - f4 && f <= f3 + f4 && f2 >= M3 - f4 && f2 <= M3 + f4 && (ca1Var = (ca1) ba1Var.n.get(i3, null)) != null) {
                    return ca1Var;
                }
                i++;
                if (i >= 7) {
                    i2++;
                    i = 0;
                }
            }
        }
        return null;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
        final ca1 a;
        lr5 lr5Var;
        super.onLongPress(motionEvent);
        ba1 ba1Var = this.b;
        ea1 ea1Var = ba1Var.y;
        if (ea1Var.i0 != 0 || nm.S1() || (a = a(motionEvent.getX(), motionEvent.getY())) == null) {
            return;
        }
        final byte b = 0;
        try {
            ba1Var.performHapticFeedback(0);
        } catch (Exception unused) {
        }
        Bundle bundle = new Bundle();
        long j = ea1Var.y;
        if (j > 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        bundle.putInt("start_from_date", a.h);
        bundle.putBoolean("need_remove_previous_same_chat_activity", false);
        yv1 yv1Var = new yv1(bundle);
        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert, 0, ea1Var.getResourceProvider(), ea1Var.getParentActivity());
        ane.h(yle.A8, ea1Var.getResourceProvider(), actionBarPopupWindow$ActionBarPopupWindowLayout);
        final byte b2 = 1;
        a8 a8Var = new a8(ea1Var.getParentActivity(), true, false);
        a8Var.k(fj6.M0(2131748707, null), R.drawable.msg_message, null);
        a8Var.setMinimumWidth(ex7.p2);
        a8Var.setOnClickListener(new View.OnClickListener(this) { // from class: x91
            public final /* synthetic */ z91 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                lr5 lr5Var2;
                lr5 lr5Var3;
                lr5 lr5Var4;
                lr5 lr5Var5;
                byte b3 = b;
                ca1 ca1Var = a;
                z91 z91Var = this.b;
                switch (b3) {
                    case 0:
                        ea1 ea1Var2 = z91Var.b.y;
                        lr5Var2 = ((e) ea1Var2).parentLayout;
                        if (lr5Var2 != null) {
                            lr5Var3 = ((e) ea1Var2).parentLayout;
                            if (lr5Var3.getFragmentStack().size() >= 3) {
                                lr5Var4 = ((e) ea1Var2).parentLayout;
                                List fragmentStack = lr5Var4.getFragmentStack();
                                lr5Var5 = ((e) ea1Var2).parentLayout;
                                e eVar = (e) fragmentStack.get(lr5Var5.getFragmentStack().size() - 3);
                                if (eVar instanceof yv1) {
                                    nm.i3(new kw0(z91Var, (yv1) eVar, ca1Var, (byte) 12), 300L);
                                }
                            }
                        }
                        ea1Var2.finishPreviewFragment();
                        break;
                    default:
                        ea1 ea1Var3 = z91Var.b.y;
                        int i = ca1Var.h;
                        ea1Var3.U = i;
                        ea1Var3.T = i;
                        ea1Var3.K = true;
                        ea1Var3.K0();
                        ea1Var3.B0();
                        ea1Var3.finishPreviewFragment();
                        break;
                }
            }
        });
        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var);
        if (ea1Var.h0) {
            a8 a8Var2 = new a8(ea1Var.getParentActivity(), false, false);
            a8Var2.k(fj6.M0(2131745173, null), R.drawable.msg_select, null);
            a8Var2.setMinimumWidth(ex7.p2);
            a8Var2.setOnClickListener(new View.OnClickListener(this) { // from class: x91
                public final /* synthetic */ z91 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    lr5 lr5Var2;
                    lr5 lr5Var3;
                    lr5 lr5Var4;
                    lr5 lr5Var5;
                    byte b3 = b2;
                    ca1 ca1Var = a;
                    z91 z91Var = this.b;
                    switch (b3) {
                        case 0:
                            ea1 ea1Var2 = z91Var.b.y;
                            lr5Var2 = ((e) ea1Var2).parentLayout;
                            if (lr5Var2 != null) {
                                lr5Var3 = ((e) ea1Var2).parentLayout;
                                if (lr5Var3.getFragmentStack().size() >= 3) {
                                    lr5Var4 = ((e) ea1Var2).parentLayout;
                                    List fragmentStack = lr5Var4.getFragmentStack();
                                    lr5Var5 = ((e) ea1Var2).parentLayout;
                                    e eVar = (e) fragmentStack.get(lr5Var5.getFragmentStack().size() - 3);
                                    if (eVar instanceof yv1) {
                                        nm.i3(new kw0(z91Var, (yv1) eVar, ca1Var, (byte) 12), 300L);
                                    }
                                }
                            }
                            ea1Var2.finishPreviewFragment();
                            break;
                        default:
                            ea1 ea1Var3 = z91Var.b.y;
                            int i = ca1Var.h;
                            ea1Var3.U = i;
                            ea1Var3.T = i;
                            ea1Var3.K = true;
                            ea1Var3.K0();
                            ea1Var3.B0();
                            ea1Var3.finishPreviewFragment();
                            break;
                    }
                }
            });
            actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var2);
            a8 a8Var3 = new a8(ea1Var.getParentActivity(), false, true);
            a8Var3.k(fj6.M0(2131752012, null), R.drawable.msg_delete, null);
            a8Var3.setMinimumWidth(ex7.p2);
            a8Var3.setOnClickListener(new View.OnClickListener(this) { // from class: y91
                public final /* synthetic */ z91 b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    lr5 lr5Var2;
                    lr5 lr5Var3;
                    lr5 lr5Var4;
                    byte b3 = b;
                    z91 z91Var = this.b;
                    switch (b3) {
                        case 0:
                            ea1 ea1Var2 = z91Var.b.y;
                            lr5Var2 = ((e) ea1Var2).parentLayout;
                            if (lr5Var2.getFragmentStack().size() >= 3) {
                                lr5Var3 = ((e) ea1Var2).parentLayout;
                                List fragmentStack = lr5Var3.getFragmentStack();
                                lr5Var4 = ((e) ea1Var2).parentLayout;
                                e eVar = (e) fragmentStack.get(lr5Var4.getFragmentStack().size() - 3);
                                if (eVar instanceof yv1) {
                                    qk.q(ea1Var2, 1, ea1Var2.getMessagesController().b2(Long.valueOf(ea1Var2.y)), null, false, new gj2(z91Var, (yv1) eVar, false, (byte) 13), null);
                                }
                            }
                            ea1Var2.finishPreviewFragment();
                            break;
                        default:
                            z91Var.b.y.finishPreviewFragment();
                            break;
                    }
                }
            });
            actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var3);
        }
        actionBarPopupWindow$ActionBarPopupWindowLayout.setFitItems(true);
        ea1Var.w = new ub((byte) 4, this.a, this);
        ea1Var.w.setOnClickListener(new View.OnClickListener(this) { // from class: y91
            public final /* synthetic */ z91 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                lr5 lr5Var2;
                lr5 lr5Var3;
                lr5 lr5Var4;
                byte b3 = b2;
                z91 z91Var = this.b;
                switch (b3) {
                    case 0:
                        ea1 ea1Var2 = z91Var.b.y;
                        lr5Var2 = ((e) ea1Var2).parentLayout;
                        if (lr5Var2.getFragmentStack().size() >= 3) {
                            lr5Var3 = ((e) ea1Var2).parentLayout;
                            List fragmentStack = lr5Var3.getFragmentStack();
                            lr5Var4 = ((e) ea1Var2).parentLayout;
                            e eVar = (e) fragmentStack.get(lr5Var4.getFragmentStack().size() - 3);
                            if (eVar instanceof yv1) {
                                qk.q(ea1Var2, 1, ea1Var2.getMessagesController().b2(Long.valueOf(ea1Var2.y)), null, false, new gj2(z91Var, (yv1) eVar, false, (byte) 13), null);
                            }
                        }
                        ea1Var2.finishPreviewFragment();
                        break;
                    default:
                        z91Var.b.y.finishPreviewFragment();
                        break;
                }
            }
        });
        ea1Var.w.setVisibility(8);
        ea1Var.w.setFitsSystemWindows(true);
        lr5Var = ((e) ea1Var).parentLayout;
        lr5Var.getOverlayContainerView().addView(ea1Var.w, euh.c(-1.0f, -1));
        ea1Var.G0();
        ea1Var.presentFragmentAsPreviewWithMenu(yv1Var, actionBarPopupWindow$ActionBarPopupWindowLayout);
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        lr5 lr5Var;
        lr5 lr5Var2;
        lr5 lr5Var3;
        lr5 lr5Var4;
        lr5 lr5Var5;
        ca1 a;
        dc7 dc7Var;
        hj8 hj8Var;
        ba1 ba1Var = this.b;
        ea1 ea1Var = ba1Var.y;
        lr5Var = ((e) ea1Var).parentLayout;
        if (lr5Var != null) {
            if (((ea1Var.i0 == 1 && ba1Var.n != null) || ea1Var.j0 != null) && (a = a(motionEvent.getX(), motionEvent.getY())) != null && (dc7Var = a.a) != null && (hj8Var = ea1Var.Q) != null) {
                if (ea1Var.j0 != null) {
                    lmb orCreateStoryViewer = ea1Var.getOrCreateStoryViewer();
                    Context context = ba1Var.getContext();
                    dc7 dc7Var2 = a.a;
                    TL_stories.StoryItem storyItem = dc7Var2.l;
                    int j1 = dc7Var2.j1();
                    pfb pfbVar = ea1Var.j0;
                    j75 j75Var = ea1Var.k0;
                    orCreateStoryViewer.h = t9f.w0;
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(Long.valueOf(pfbVar.d));
                    orCreateStoryViewer.S0 = j1;
                    orCreateStoryViewer.K(context, storyItem, arrayList, 0, pfbVar, null, j75Var, true);
                } else {
                    int j12 = dc7Var.j1();
                    int i = a.c;
                    nsa nsaVar = (nsa) hj8Var.b;
                    dsa[] dsaVarArr = nsaVar.i1;
                    int i2 = -1;
                    for (int i3 = 0; i3 < dsaVarArr[0].a.size(); i3++) {
                        if (((dc7) dsaVarArr[0].a.get(i3)).j1() == j12) {
                            i2 = i3;
                        }
                    }
                    lra R = nsaVar.R(0);
                    if (i2 < 0 || R == null) {
                        nsaVar.C0(0, j12, i, true);
                    } else {
                        nsaVar.w();
                        R.s.g1(i2, 0);
                    }
                    if (R != null) {
                        R.K = j12;
                        R.L = false;
                    }
                    ea1Var.finishFragment();
                }
            }
            if (ba1Var.n != null) {
                if (ea1Var.K) {
                    ca1 a2 = a(motionEvent.getX(), motionEvent.getY());
                    if (a2 != null) {
                        ValueAnimator valueAnimator = ea1Var.V;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                            ea1Var.V = null;
                        }
                        int i4 = ea1Var.T;
                        if (i4 == 0 && ea1Var.U == 0) {
                            int i5 = a2.h;
                            ea1Var.U = i5;
                            ea1Var.T = i5;
                        } else {
                            int i6 = a2.h;
                            int i7 = ea1Var.U;
                            if (i4 == i6) {
                                if (i7 == i6) {
                                    ea1Var.U = 0;
                                    ea1Var.T = 0;
                                } else {
                                    ea1Var.T = i7;
                                }
                            } else if (i7 == i6) {
                                ea1Var.U = i4;
                            } else if (i4 != i7) {
                                ea1Var.U = i6;
                                ea1Var.T = i6;
                            } else if (i6 > i7) {
                                ea1Var.U = i6;
                            } else {
                                ea1Var.T = i6;
                            }
                        }
                        ea1Var.K0();
                        ea1Var.B0();
                        return false;
                    }
                } else {
                    ca1 a3 = a(motionEvent.getX(), motionEvent.getY());
                    if (a3 != null) {
                        lr5Var2 = ((e) ea1Var).parentLayout;
                        if (lr5Var2 != null) {
                            lr5Var3 = ((e) ea1Var).parentLayout;
                            if (lr5Var3.getFragmentStack().size() >= 2) {
                                lr5Var4 = ((e) ea1Var).parentLayout;
                                List fragmentStack = lr5Var4.getFragmentStack();
                                lr5Var5 = ((e) ea1Var).parentLayout;
                                e eVar = (e) fragmentStack.get(lr5Var5.getFragmentStack().size() - 2);
                                if (eVar instanceof yv1) {
                                    ea1Var.finishFragment();
                                    ((yv1) eVar).w8(a3.h);
                                    return false;
                                }
                            }
                        }
                    }
                    if (a3 != null && ea1Var.R != null) {
                        ea1Var.finishFragment();
                        ea1Var.R.w8(a3.h);
                    }
                }
            }
        }
        return false;
    }
}
